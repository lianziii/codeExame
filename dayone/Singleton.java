package dayone;
/*单例模式的核心是保证一个类仅有一个实例，并提供一个全局访问点，常用于工具类、配置管理等场景（如日志工厂、数据库连接池）。
核心实现方案：
    我采用 “双重检查锁定” 方案，通过三步保证唯一性：
    私有构造方法阻止外部创建实例；
    静态变量instance存储唯一实例；
    getInstance()方法通过双重检查 + 同步机制控制实例创建。
线程安全保证：
    同步块synchronized(Singleton.class)确保多线程并发时，只有一个线程能执行实例创建逻辑；
    双重检查（两次instance == null）：
        第一次避免无意义的同步开销，第二次防止多线程等待同步块时重复创建；
volatile关键字防止指令重排序：new Singleton()在 JVM 中可能拆分为 “分配内存→初始化对象→赋值给 instance”，volatile保证这三步按顺序执行，避免其他线程获取到未初始化的空实例。 */
public class Singleton {
    private static volatile Singleton instance;
    private Singleton(){};

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized(Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }

        return instance;
    }
    
    
    public static void main(String[] args) {
        Singleton instance1 = Singleton.getInstance();
        Singleton instance2 = Singleton.getInstance();

        System.out.println("实例1的哈希码:"+ instance1.hashCode());
        System.out.println("实例2的哈希码:"+ instance2.hashCode());
        System.out.println("两个实例是否相同: " + (instance1 == instance2));
    }


}
