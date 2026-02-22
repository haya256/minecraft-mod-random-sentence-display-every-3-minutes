# Random Sentence Display MOD

3分ごとにランダムな文章をチャットに表示する Minecraft Fabric MOD です。

## 機能

- ワールドにいる間、3分ごとにランダムな文章がチャットに表示される
- 表示する文章はテキストファイルで自由にカスタマイズ可能

## 対応バージョン

| Minecraft | Fabric Loader | Fabric API |
|-----------|--------------|------------|
| 1.21.11   | >= 0.15.0    | 0.141.3+   |

## インストール

1. [Fabric Loader](https://fabricmc.net/use/) をインストール
2. [Fabric API](https://modrinth.com/mod/fabric-api) を `mods/` フォルダに入れる
3. このMODの `.jar` ファイルを `mods/` フォルダに入れる

## 文章のカスタマイズ

初回起動後、Minecraft フォルダ内に `config/random-sentence.txt` が自動生成されます。

```
# random-sentence.txt
# 1行につき1つの文章を書いてください。
# '#' で始まる行はコメントとして無視されます。

今日も一日頑張りましょう！
水分補給を忘れずに！
休憩も大切ですよ。
```

ファイルを編集してゲームを再起動すると、新しい文章が反映されます。

## ビルド

```bash
./gradlew build
```

`build/libs/` に `.jar` が生成されます。

## ライセンス

[MIT License](LICENSE)
