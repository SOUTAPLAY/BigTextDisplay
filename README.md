# BigTextDisplay

📱 アプリを開いた瞬間にテキスト入力または音声入力で入力した文字を、スマホ画面いっぱいに大きく表示するAndroidアプリです。

## 機能

- ✍️ **テキスト入力** — キーボードでテキストを入力して画面全体に表示
- 🎤 **音声入力** — マイクボタンで音声認識し、認識結果を画面全体に表示
- 🔡 **自動フォントサイズ調整** — 文字数に応じて最適なサイズに自動調整
- 🌑 **黒背景・白文字** — 視認性が高いデザイン
- 👆 **タップで戻る** — 表示中のテキストをタップすると入力画面に戻る

## スクリーンショット

| 入力画面 | 表示画面 |
|---------|--------|
| テキスト入力 / 音声入力ボタン | 画面いっぱいに大きく表示 |

## APKダウンロード

[Releases](https://github.com/SOUTAPLAY/BigTextDisplay/releases) から最新の APK をダウンロードしてインストールできます。

> ⚠️ インストール前に「提供元不明のアプリ」を許可してください。

## ビルド方法

```bash
git clone https://github.com/SOUTAPLAY/BigTextDisplay.git
cd BigTextDisplay
./gradlew assembleDebug
# APK は app/build/outputs/apk/debug/app-debug.apk に生成されます
```

## 必要な権限

- `RECORD_AUDIO` — 音声入力に使用
- `INTERNET` — Google音声認識サービスに使用

## 技術スタック

- **言語**: Kotlin
- **最小SDK**: API 26 (Android 8.0)
- **ターゲットSDK**: API 34 (Android 14)
- **ViewBinding** 使用
- **GitHub Actions** でAPKを自動ビルド・リリース

## ライセンス

MIT License
