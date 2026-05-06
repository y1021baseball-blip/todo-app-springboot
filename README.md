# ToDoアプリ

Spring Bootを使用して作成したToDo管理アプリです。

## アプリ概要

タスクの追加・一覧表示・更新・削除・完了管理ができます。

---

## 使用技術

### バックエンド
- Java 17
- Spring Boot
- Spring Data JPA

### フロントエンド
- HTML
- CSS
- JavaScript

### データベース
- H2 Database

---

## 機能一覧

- タスク追加
- タスク一覧表示
- タスク更新
- タスク削除
- 完了チェック機能
- 完了時の取り消し線表示

---

## 工夫した点

- REST APIを利用してフロントエンドとバックエンドを連携
- fetch APIによる非同期通信を実装
- 完了状態に応じて取り消し線を表示
- シンプルで使いやすいUIを意識

---

## 起動方法

```bash
git clone https://github.com/y1021baseball-blip/todo-app-springboot.git
cd todo-app-springboot
./mvnw spring-boot:run


## アプリURL

https://todo-app-springboot-production.up.railway.app