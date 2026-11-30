# 聚光听读

英文逐词 / 意群高亮听读。屏幕只显示正在播放的单词或意群，右下角竖向推子无极调速（0.3×–2.0×），推到最底停止并显示中文含义。

- 语音：OpenAI gpt-4o-mini-tts 人声，Whisper 词级时间戳对齐，文字与声音同步
- 意群与中文释义：gpt-4o-mini
- 没有 Key 时用手机系统语音

## 下载
到 [Releases](../../releases/latest) 下载最新 apk 安装。签名固定，新版本可直接覆盖安装。

## 结构
- `app/src/main/assets/index.html`：界面与全部逻辑
- `app/src/main/java/app/spotlight/listen/MainActivity.kt`：WebView 外壳与系统语音桥
- `.github/workflows/build.yml`：push 到 main 自动编译并发布 Release
