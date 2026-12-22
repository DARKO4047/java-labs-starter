package edu.course.lab04;

public class ChainedHashTable {
    private Entry[] table = new Entry[16];
    private int size;
    private int getIndex(IssueId key){
        return Math.floorMod(key.hashCode(), table.length);
    }
    public void put(IssueId key, ProjectTask value){
        int index = getIndex(key);
        Entry current = table[getIndex(key)];
        while (current != null){
            if(key.equals(current.key)){
                current.value=value;
                return;
            }else {
                current=current.next;
            }
        }
        table[index] = new Entry(key, value, table[index]);
        size++;
    }

    public ProjectTask get(IssueId key ){
        int index = getIndex(key);
        Entry current = table[getIndex(key)];
        while (current != null){
            if(key.equals(current.key)){
                return current.value;
            }else {
                current=current.next;
            }
        }
        return null;
    }
    public ProjectTask remove(IssueId key) {
        int index = getIndex(key);
        Entry current = table[index];
        Entry previous = null;
        while (current != null) {
            if (key.equals(current.key)) {
                ProjectTask deletedTask = current.value;
                if (previous == null) {
                    table[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return deletedTask;
            } else {
                previous = current;
                current = current.next;
            }
        }
        return null;
    }

    public boolean containsKey(IssueId key){
        int index = getIndex(key);
        Entry current = table[index];
        while (current != null){
            if (key.equals(current.key)){
                return true;
            }else {
                current=current.next;
            }
        }
        return false;
    }

    public int getSize(){
        return size;
    }

    private static class Entry{
        private final IssueId key;
        private ProjectTask value;
        private Entry next;
        private Entry(IssueId key, ProjectTask value, Entry next){
            this.key=key;
            this.next=next;
            this.value=value;
        }
    }
}
