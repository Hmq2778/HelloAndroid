# HelloAndroid —— 实验1：Android 开发基础

本仓库是《移动软件开发》实验1的成果，按照实验指导书要求完成：安装并配置 Android Studio、创建第一个 Android 工程、配置 Android 工程忽略文件，并将工程同步至 GitHub / Gitee。

## 一、实验目的

1. 掌握 Android Studio 的安装与基本配置。
2. 了解 Android 官方开发者文档与课程 CSDN 博客等学习资料。
3. 创建并运行第一个 Android 工程。
4. 掌握 Git 的基本使用，将 Android 工程同步到 GitHub（或 Gitee）。

## 二、实验环境

| 项目 | 版本 / 说明 |
| --- | --- |
| 操作系统 | Windows |
| 开发工具 | Android Studio |
| 构建工具 | Gradle 8.9 + Android Gradle Plugin 8.7.0 |
| JDK | JDK 17 |
| 编译 SDK | compileSdk 35（targetSdk 34，minSdk 24） |
| 开发语言 | Java 17 |
| 版本控制 | Git |

## 三、实验步骤

### 1. 安装 Android Studio

- 下载地址：[https://developer.android.google.cn/studio](https://developer.android.google.cn/studio)
- 安装时保持默认组件（Android SDK、Android SDK Platform-Tools、Android Emulator）即可。
- 首次新建项目时会自动下载 Gradle 与依赖库，需保持网络畅通；国内网络可在 `settings.gradle` 中配置阿里云 Maven 镜像（本工程已配置）。

### 2. 阅读预备知识

- 课程官方博客（Android Studio 安装、参考资料与常见 Bug）：[http://blog.csdn.net/fjnu_se/article/details/53734874](http://blog.csdn.net/fjnu_se/article/details/53734874)
- Android 开发者基础：[https://developer.android.google.cn/develop/index.html](https://developer.android.google.cn/develop/index.html)
- 应用基础组件：[https://developer.android.google.cn/guide/components/fundamentals.html](https://developer.android.google.cn/guide/components/fundamentals.html)

### 3. 创建第一个 Android 工程

在 Android Studio 中选择 **New Project → Empty Views Activity**，按下表填写后点击 Finish：

| 配置项 | 取值 |
| --- | --- |
| Name | HelloAndroid |
| Package name | com.example.helloworld |
| Language | Java |
| Minimum SDK | API 24 |
| Build configuration language | Groovy DSL |

工程创建完成后，修改 `MainActivity` 与 `activity_main.xml`，实现一个包含标题、说明文字和按钮的简单界面，点击按钮弹出 Toast 提示。

### 4. 配置忽略文件

将 GitHub 官方 [Android.gitignore](https://github.com/github/gitignore/blob/master/Android.gitignore) 的内容复制到工程根目录的 `.gitignore` 中，忽略以下内容：

- Gradle 构建产物：`.gradle/`、`build/`
- 本机配置：`local.properties`（包含本机 SDK 路径，不能提交）
- Android Studio 配置：`.idea/`、`*.iml`
- 日志、APK、签名文件、Profiling 文件等

### 5. 同步至 GitHub / Gitee

1. 注册 GitHub（或 Gitee）账号并安装 Git：[https://git-scm.com/](https://git-scm.com/)
2. 在 GitHub 上新建空仓库（不要勾选 README、.gitignore、License）。
3. 在工程根目录执行：

```bash
git init -b main
git add .
git commit -m "实验1：创建第一个 Android 工程"
git remote add origin https://github.com/<你的用户名>/HelloAndroid.git
git push -u origin main
```

也可以使用 Android Studio 的 **Git → GitHub → Share Project on GitHub** 直接同步，参考：
- 命令行方式：[http://blog.csdn.net/fjnu_se/article/details/66472625](http://blog.csdn.net/fjnu_se/article/details/66472625)
- Android Studio 同步：[http://blog.csdn.net/fjnu_se/article/details/56683934](http://blog.csdn.net/fjnu_se/article/details/56683934)

## 四、项目结构

```
HelloAndroid/
├── app/
│   ├── build.gradle                  # 模块构建配置
│   ├── proguard-rules.pro            # 混淆规则
│   └── src/main/
│       ├── AndroidManifest.xml       # 应用清单
│       ├── java/com/example/helloworld/
│       │   └── MainActivity.java     # 主界面：按钮点击弹出 Toast
│       └── res/
│           ├── drawable/ic_launcher.xml
│           ├── layout/activity_main.xml
│           └── values/               # strings、colors、themes
├── gradle/wrapper/                   # Gradle Wrapper
├── build.gradle                      # 根构建配置（AGP 8.7.0）
├── settings.gradle                   # 仓库镜像与模块声明
├── gradle.properties                 # 构建参数
├── gradlew / gradlew.bat             # 构建脚本
└── .gitignore                        # Android 官方忽略规则
```

## 五、运行与构建

**Android Studio 运行**：打开工程，等待 Gradle Sync 完成后，选择模拟器或真机，点击 Run。

**命令行构建**（需 JDK 17）：

```bash
# Windows
gradlew.bat assembleDebug

# macOS / Linux
./gradlew assembleDebug
```

生成的安装包位于 `app/build/outputs/apk/debug/app-debug.apk`。

## 六、运行效果

- 界面标题：`Hello Android!`
- 副标题：`实验1 · Android 开发基础 / 第一个 Android 工程`
- 点击「开始实验」按钮，弹出 Toast：`实验1 运行成功！`

## 七、常见问题

| 问题 | 解决方法 |
| --- | --- |
| Gradle 同步慢或失败 | 检查网络，使用 `settings.gradle` 中已配置的阿里云镜像 |
| 提示 JDK 版本不兼容 | 在 `File → Settings → Build Tools → Gradle` 中将 Gradle JDK 设为 JDK 17 |
| 工程路径含中文导致构建失败 | 已在 `gradle.properties` 中设置 `android.overridePathCheck=true` |
| 误提交 `local.properties` | 该文件已加入 `.gitignore`，执行 `git rm --cached local.properties` 后重新提交 |
