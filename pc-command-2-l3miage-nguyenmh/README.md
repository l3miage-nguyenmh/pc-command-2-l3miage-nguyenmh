# Dự án 2 — Điều khiển nhà thông minh bằng Command

Dự án minh họa **Command pattern** bằng một tình huống thực tế khác với điều khiển drone: một remote điều khiển đèn phòng khách và nhiệt độ bộ điều nhiệt. Mỗi yêu cầu được đóng gói thành một đối tượng; remote không cần biết chi tiết phần cứng. Lịch sử lệnh cho phép hoàn tác thao tác gần nhất.

## Bài toán và hành vi

Ban đầu đèn tắt, nhiệt độ đặt là `20.0°C`. Chương trình thực hiện:

1. Bật đèn phòng khách.
2. Đặt nhiệt độ thành `21.5°C`.
3. Tắt đèn.
4. Hoàn tác: đèn bật lại.
5. Hoàn tác lần nữa: nhiệt độ trở về `20.0°C`.

Nhiệt độ được giới hạn trong khoảng `5°C..30°C`. Lệnh không hợp lệ phát sinh `IllegalArgumentException` và không được ghi vào lịch sử hoàn tác.

## Vai trò trong Command pattern

| Vai trò | Thành phần | Trách nhiệm |
|---|---|---|
| Command | `Command` | Khai báo `execute()` và `undo()`. |
| Concrete Command | `TurnLivingRoomLightOnCommand`, `TurnLivingRoomLightOffCommand`, `SetThermostatTemperatureCommand` | Lưu yêu cầu, gọi receiver và lưu trạng thái cũ để hoàn tác. |
| Receiver | `HomeAutomationSystem` | Quản lý trạng thái thiết bị và áp dụng các thao tác thực tế. |
| Invoker | `HomeRemoteControl` | Nhận command, thực thi và quản lý lịch sử hoàn tác. |
| Client | `Main.kt` | Khởi tạo receiver, tạo command và gắn command vào remote. |

```mermaid
classDiagram
    class Command {
        <<interface>>
        +execute()
        +undo()
    }
    class TurnLivingRoomLightOnCommand
    class TurnLivingRoomLightOffCommand
    class SetThermostatTemperatureCommand
    class HomeAutomationSystem {
        +livingRoomLightOn: Boolean
        +thermostatTemperature: Double
        +setLivingRoomLight(on)
        +setThermostatTemperature(temperature)
    }
    class HomeRemoteControl {
        -history: MutableList~Command~
        +execute(command)
        +undo(): Boolean
    }
    Command <|.. TurnLivingRoomLightOnCommand
    Command <|.. TurnLivingRoomLightOffCommand
    Command <|.. SetThermostatTemperatureCommand
    TurnLivingRoomLightOnCommand --> HomeAutomationSystem : receiver
    TurnLivingRoomLightOffCommand --> HomeAutomationSystem : receiver
    SetThermostatTemperatureCommand --> HomeAutomationSystem : receiver
    HomeRemoteControl o--> Command : invokes
```

Hai sơ đồ PlantUML có thể mở hoặc render trực tiếp:

- [Sơ đồ lớp](docs/diagram-class.puml)
- [Sơ đồ tuần tự](docs/diagram-sequence.puml)

## Cách chương trình chạy

Ví dụ khi remote nhận `TurnLivingRoomLightOffCommand`:

1. Client tạo command và truyền receiver (`HomeAutomationSystem`) vào command.
2. Client gọi `remote.execute(command)`.
3. Invoker gọi `command.execute()`; command yêu cầu receiver tắt đèn và ghi nhớ trạng thái đèn trước đó.
4. Chỉ khi `execute()` thành công, invoker mới đưa command vào lịch sử.
5. Khi gọi `remote.undo()`, invoker lấy command mới nhất, gọi `undo()` để khôi phục trạng thái trước đó, rồi bỏ lệnh khỏi lịch sử.

Do đó remote chỉ làm việc với interface `Command`. Thêm thiết bị hoặc loại lệnh mới không đòi hỏi viết lại invoker. Lưu ý: đây là lịch sử undo trong bộ nhớ của một lần chạy, không phải nhật ký bền vững.

## Cấu trúc mã nguồn

```text
src/
├── main/kotlin/fr/uga/miage/m1/homeautomation/
│   ├── HomeAutomationSystem.kt
│   ├── HomeRemoteControl.kt
│   ├── Main.kt
│   └── commands/
│       ├── Command.kt
│       ├── SetThermostatTemperatureCommand.kt
│       ├── TurnLivingRoomLightOffCommand.kt
│       └── TurnLivingRoomLightOnCommand.kt
└── test/kotlin/fr/uga/miage/m1/homeautomation/
    ├── HomeRemoteControlTest.kt
    └── commands/HomeCommandsTest.kt
```

## Chạy và kiểm thử

Cần JDK 21 và Maven:

```bash
mvn test
mvn exec:java
```

Các kiểm thử xác minh trạng thái thiết bị sau khi thực thi, undo theo thứ tự LIFO, undo khi lịch sử rỗng, cũng như việc từ chối nhiệt độ ngoài giới hạn mà không làm thay đổi thiết bị hoặc lịch sử.
