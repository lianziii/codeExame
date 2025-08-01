package dayone;

import java.util.*;
/*
1. LRU（最近最少使用）缓存的核心原理：它是一种缓存淘汰策略，当缓存容量达到上限时，会优先移除最久未被使用的数据，而最近访问（包括新增和查询）的数据会被标记为 "活跃"。
2. 实现这种机制，我选择了 "双向链表 + 哈希表" 的组合方案，原因是：
    双向链表用于维护数据的访问顺序：最近使用的放在头部，最久未用的放在尾部，这样淘汰时直接移除尾部节点即可
    哈希表（HashMap）用于实现 O (1) 时间复杂度的查找：键映射到对应的链表节点，避免在链表中遍历查找
3. 具体实现细节：
    用一个虚拟头节点（dummy）简化链表的边界处理，形成循环双向链表结构
4. 核心方法设计：
    get (key)：通过哈希表找到节点，若存在则将其移到链表头部（标记为最近使用），返回值；否则返回 - 1
    put (key, val)：如果键已存在，更新值并移到头部；如果是新键，创建节点并插入头部。当容量超限，移除链表尾部节点（最久未用），同时从哈希表中删除对应条目
5. 辅助操作：
    封装了 removeNode（从链表中移除节点）和 addHead（将节点插入头部）方法，保证链表操作的一致性
6. 时间复杂度方面，get 和 put 操作都是 O (1)，因为哈希表查找、链表的插入和删除都是常数时间。
7. 空间复杂度是 O (capacity)，因为最多存储 capacity 个键值对。
 */
public class LRU {
    public class Node {
        int key;
        int val;
        Node pre;
        Node next;

        Node (int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    private final int capacity;
    private final Node dummy = new Node(-1, -1);
    private final Map<Integer, Node> keyToNode= new HashMap<>();

    public LRU (int capacity) {
        this.capacity = capacity;
        dummy.pre = dummy;
        dummy.next = dummy;
    }

    public int get (int key) {
        Node node = getNode(key);
        if (node == null) {
            return -1;
        }

        return node.val;
    } 

    public void put(int key, int val) {
        Node node = getNode(key);
        if (node != null) {
            node.val = val;
        }

        Node NewNode = new Node(key, val);
        keyToNode.put(key, NewNode);
        addHead(NewNode);

        if (keyToNode.size() > capacity) {
            Node lastNode = dummy.pre;
            keyToNode.remove(lastNode.key);
            removeNode(lastNode);
        }
    }

    private Node getNode(int key) {
        if (!keyToNode.containsKey(key)) {
            return null;
        }

        Node node = keyToNode.get(key);
        removeNode(node);
        addHead(node);

        return node;
    }

    private void addHead (Node node){
        node.pre = dummy;
        node.next = dummy.next;
        node.pre.next = node;
        node.next.pre = node;
    }

    private void removeNode (Node node) {
        node.pre.next = node.next;
        node.next.pre = node.pre;
    }

    public static void main(String[] args) {
        LRU cache = new LRU(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1)); // 返回 1
        cache.put(3, 3); // 该操作会使得键 2 作废
        System.out.println(cache.get(2)); // 返回 -1 (未找到)
        cache.put(4, 4); // 该操作会使得键 1 作废
        System.out.println(cache.get(1)); // 返回 -1 (未找到)
        System.out.println(cache.get(3)); // 返回 3
        System.out.println(cache.get(4)); 
    }
}
