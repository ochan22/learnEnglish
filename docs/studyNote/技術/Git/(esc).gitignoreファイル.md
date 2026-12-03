# 基本
意図的に追跡しないファイルを指定する。
記述したファイルはGitの管理から外される（未追跡になる）。ただし、.gitignoreへの追加前に追跡していた場合、改めて未追跡にする（rm --cached）必要がある。
ワイルドカードを使用して記述可能。
# 対象ファイル
ファイル構成
```
project/file
project/src/.gitignore
project/src/file
project/src/dir/file
project/src/dir/other
```
## ファイル・ディレクトリ名のみ
.gitignoreファイル
```
file
```
対象ファイル
```
project/src/file
project/src/dir/file
```
.gitignoreと同じディレクトリ以下の全てのファイルとディレクトリを対象にする。
## 相対パス
.gitignoreファイル
```
/file
```
対象ファイル
```
project/src/file
```
.gitignoreのあるディレクトリをカレントディレクトリとした相対パスで記述する。
## ディレクトリ指定
.gitignoreファイル
```
/dir/
```
対象ファイル
```
project/src/dir/file
project/src/dir/other
```
ディレクトリのみ対象にする場合、ディレクトリ名の後に/を付ける。
相対パスで表記しない場合、.gitignore以下の全ての同じ名前のディレクトリが対象になる。
# 除外
.gitignoreファイル
```
/dir/*
!/dir/other
```
対象ファイル
```
project/src/dir/file
```
!を先頭に付けることで、そのファイルを追跡対象に上書きする。
ディレクトリごと追跡対象外にした場合、その中のファイルは追跡対象に上書きできない。そのため、ワイルドカード(* )を使用してディレクトリ内の全てのファイルとして記述する必要がある。