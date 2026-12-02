# Jakarta EE & MicroProfile Advent Calendar 2026 の12月4日のCDIクイズ  

## セットアップ

1. git cloneする。

```
git clone https://github.com/jjugnsjeecditips202602/dectips04.git
```

2. ビルドする

```
cd dectips04
mvn clean package
```

targetフォルダ直下に「dectips04-0.0.1-SNAPSHOT.war」が作成されていることを確認

3. WildFlyまたはJBoss EAPにwarをデプロイ

jboss-cliまたは管理コンソールでwarをデプロイする。

jboss-cliでデプロイする際のコマンド例

```
deploy C:\dev\dectips04\target\dectips04-0.0.1-SNAPSHOT.war --force
```

次のようにビルドが失敗することを確認

```
{"WFLYCTL0062: 複合演算が失敗しロールバックされました。失敗した操作:" => {"操作 step-2" => {"WFLYCTL0080: サービスに問題がありました" => {"jboss.depl
oyment.unit.\"dectips04-0.0.1-SNAPSHOT.war\".undertow-deployment" => "java.lang.RuntimeException: jakarta.ejb.EJBExcept
ion: java.lang.IllegalStateException: EJBタイマーの初回実行がまだ開始されていません（初期化遅延中）。
    Caused by: java.lang.RuntimeException: jakarta.ejb.EJBException: java.lang.IllegalStateException: EJBタイマーの初回実行がまだ開始
されていません（初期化遅延中）。
    Caused by: jakarta.ejb.EJBException: java.lang.IllegalStateException: EJBタイマーの初回実行がまだ開始されていません（初期化遅延中）。
    Caused by: java.lang.IllegalStateException: EJBタイマーの初回実行がまだ開始されていません（初期化遅延中）。"}}}}
```

さて、本題のクイズです。

EJBタイマーはTimeoutExampleを初期化してから、約5分後(300秒後)に起動するように実装されています。

EJBタイマーの初回実行遅延時間を変更することなく、デプロイが成功するように改修し、次のRESTful APIが下記の通りにレスポンスを返すことを動作確認してください。



## 動作確認

ブラウザのURLに、
```
http://localhost:8080/dectips04-0.0.1-SNAPSHOT/restdec4/started1st
```
と打ち込み、EJBタイマーの初回実行前は、「HelloTipsDec04 isSetTimeoutExample ? -> true isFirstExecutionStarted ? -> false」と表示されること。

EJBタイマー初回実行後は、「HelloTipsDec04 isSetTimeoutExample ? -> true isFirstExecutionStarted ? -> true」と表示されること。



次に、ブラウザのURLに、
```
http://localhost:8080/dectips04-0.0.1-SNAPSHOT/restdec4/mns
```

と打ち込み、EJBタイマーの初回実行前は、「HelloTipsDec04 makeNoSense  -> The initial execution of the EJB timer has not yet begun (initialization is delayed).」が表示される。

EJBタイマー初回実行後は、「HelloTipsDec04 makeNoSense -> Proxy for view class: io.github.futokiyo.dectips04.ejb.timer.ScheduleExample of EJB: ScheduleExampleProxy for view class: io.github.futokiyo.dectips04.ejb.timer.TimeoutExample of EJB: TimeoutExample」（TimerCheckService#makeNoSense()の実行結果）が表示される。


