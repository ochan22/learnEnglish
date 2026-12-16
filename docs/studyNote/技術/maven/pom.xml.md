Project Object Modelの略
Mavenの設定を行うファイル
# dependency
```<dependencies>```の中に記述する
依存関係のアーティファクトを芋づる式にダウンロードしてくれる
# plugin
```<plugins>```の中に記述する
コンパイルやJavaFXの処理などを行う
## 内容
```
<groupId>
<artifactId>
<version>
```
プラグインの識別
```
<configuration>
```
プラグインの設定（パラメーター）
# profile
```<profiles>```の中に記述する
条件ごとにビルドの設定を変更する
- profile idの指定
- システムプロパティの指定
- JDKのバージョン
- OS
などが条件として設定できる