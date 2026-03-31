# Kotlin Multiplatform Draggable Circle Demo

## 简介

可拖拽的圆，演示 Kotlin Multiplatform 交互和动画。

## 支持平台

| 平台 | 状态 | UI 框架 |
|------|------|---------|
| Android | 支持 | Jetpack Compose |
| iOS | 支持 | SwiftUI (Kotlin Native) |
| macOS | 支持 | Compose Multiplatform |
| Windows | 支持 | Compose Multiplatform |
| Linux | 支持 | Compose Multiplatform |
| Web | 支持 | Compose Web (Kotlin/JS) |

## 运行

```bash
cd kotlin-multiplatform-draggable-circle-demo

# macOS / Windows / Linux (桌面)
./gradlew run

# Android (需 Android SDK)
./gradlew run

# Web (Kotlin/JS)
./gradlew jsBrowserRun
```

## 构建发布版

```bash
# 构建 macOS / Windows / Linux 桌面应用
./gradlew packageUberJarForCurrentHost

# 构建 Android APK
./gradlew assembleDebug

# 构建 Android AAB
./gradlew assembleRelease

# 构建 iOS (需 Xcode，在 macOS 上)
./gradlew embedAndSignAppleFrameworkForXcode

# 构建 Web
./gradlew jsBrowserProductionWebpack

# 构建所有平台
./gradlew packageUberJarForCurrentHost && ./gradlew assembleDebug && ./gradlew jsBrowserProductionWebpack
```

## 代码讲解

### 手势检测

```kotlin
Box(
    modifier = Modifier.pointerInput(Unit) {
        detectDragGestures(
            onDragStart = { isDragging = true },
            onDragEnd = { isDragging = false },
            onDrag = { change, dragAmount ->
                change.consume()
                position = Offset(
                    position.x + dragAmount.x,
                    position.y + dragAmount.y
                )
            }
        )
    }
) { }
```

- `detectDragGestures` 捕获拖拽手势
- `dragAmount` 是每次移动的增量
- `change.consume()` 消费事件防止冒泡

### 动画效果

```kotlin
val shadowElevation by animateDpAsState(
    targetValue = if (isDragging) 20.dp else 8.dp,
    label = "shadow"
)
```

- `animateDpAsState` 创建平滑过渡动画
- 拖拽时阴影变大

### 定位

```kotlin
Box(
    modifier = Modifier.offset(
        x = (position.x - 40).dp,
        y = (position.y - 40).dp
    )
) { }
```

- `offset` 设置绝对位置
- `-40` 让圆心对齐拖拽起点

## 完整讲解（中文）

### Kotlin 多平台优势

Kotlin Multiplatform 的核心优势是**业务逻辑共享**：

- 数据模型、API 调用、业务规则可以跨平台复用
- UI 层保持平台原生体验
- 可以渐进式迁移现有项目

### Compose Multiplatform

JetBrains 的跨平台 UI 框架：
- 使用相同的 Kotlin 代码编写 UI
- 编译到各平台原生控件
- Android 开发者可以轻松上手桌面/Web 开发

### 与 Flutter 的选择

| 场景 | 推荐 |
|------|------|
| 追求 100% 代码共享 | Flutter |
| 已有 Android 团队 | Kotlin Multiplatform |
| 需要原生体验 | Kotlin Multiplatform |
| 快速跨平台 UI | Flutter |