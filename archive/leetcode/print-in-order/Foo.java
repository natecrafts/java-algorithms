class Foo {
    private final CountDownLatch latchSecond;
    private final CountDownLatch latchThird;

    public Foo() {
        latchSecond = new CountDownLatch(1);
        latchThird = new CountDownLatch(1);
    }

    public void first(Runnable printFirst) throws InterruptedException {
        // printFirst.run() outputs "first". Do not change or remove this line.
        printFirst.run();
        latchSecond.countDown();
    }

    public void second(Runnable printSecond) throws InterruptedException {
        latchSecond.await();
        // printSecond.run() outputs "second". Do not change or remove this line.
        printSecond.run();
        latchThird.countDown();
    }

    public void third(Runnable printThird) throws InterruptedException {
        latchThird.await();
        // printThird.run() outputs "third". Do not change or remove this line.
        printThird.run();
    }
}
