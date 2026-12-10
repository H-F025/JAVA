// 課題No.16 マルチスレッドの作成

class HelloThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Hello, World!");
            try {
                // 1000ミリ秒（＝1秒）待機する
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("スレッドが中断されました: " + e.getMessage());
            }
        }
    }
}

public class MultiThreadPractice {
    public static void main(String[] args) {
        // スレッドのインスタンスを作成
        HelloThread thread = new HelloThread();
        // スレッドを開始
        thread.start();

        System.out.println("メインスレッドの処理は先に完了しました！");
    }
}
