# 手順
1. ```mvn archetype:generate```を実行
2. 使用するアーキタイプを選択
	- javafx-archetype-simple：OpenJFXが公開。画面をコードで作成するシンプルなモノ。
	- javafx-archetype-fxml：OpenJFXが公開。画面をFXMLで構成する。Scene Builderが使用可能。
	- jfx-sss-fxml：Javaの授業で使用したもの。
3. groupIdを入力
	他の全てのプロジェクトと区別するための物
	逆ドメイン名を使用する
	練習等であればcom.exampleでOK
4. artifactIdを入力
	プロジェクト名
5. versionを入力
	何も入力せずにエンターでOK
6. packageを入力
	何も入力せずにエンターでOK
7. Y
	エンターを押して、生成が開始する