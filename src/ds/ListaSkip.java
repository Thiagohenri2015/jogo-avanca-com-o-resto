package ds;

public class ListaSkip {
    private SkipNode head;
    private int maxLevel;
    private int currentLevel;
    private int total = 0;

    public ListaSkip(int pVal, int pMaxLev) {
        head = new SkipNode(pVal, pMaxLev);
        maxLevel = pMaxLev;
        currentLevel = 0;
        total = total + 1;
    }

    public void insert(int pElem) {
        int random = random();
        SkipNode ins = new SkipNode(pElem, random);
        recInsert(head, ins, currentLevel - 1);

        total++;
    }

    public int getElem(int pos) {
        SkipNode node;
        node = head;
        if(pos == 0) return head.elem;
        for (int i = 0; i < pos-1; i++) {
            node = node.next[0];
        }

        return node.elem;
    }

    private void recInsert(SkipNode head, SkipNode ins, int currentLevel) {
            if(head.next[currentLevel] == null || ins.elem < head.next[currentLevel].elem) {
            if (currentLevel < ins.next.length) {
                ins.next[currentLevel] = head.next[currentLevel];
                head.next[currentLevel] = ins;
            }

            if (currentLevel == 0) return;
            recInsert(head, ins, currentLevel - 1);
        } else {
            recInsert(head.next[currentLevel], ins, currentLevel);
        }
    }

    private int random() {
        int i,j;
        double t = Math.random();

        for(i = 1, j = 2; i < maxLevel; i++, j+=j) {
            if(t * j > 1.0) break;
        }

        if(i > currentLevel) currentLevel = i;

        return i;
    }

    public boolean search(int pElem) {
        return recSearch(head, pElem, currentLevel - 1) != null;
    }

    private static SkipNode recSearch(SkipNode head, int pElem, int currentLevel) {
        if(pElem == head.elem) return head;
        while(currentLevel > 0 && head.next[currentLevel] == null) {
            currentLevel--;
        }

        if(pElem < head.next[currentLevel].elem) {
            if(currentLevel == 0) return null;
            return recSearch(head, pElem, currentLevel - 1);
        }

        return recSearch(head.next[currentLevel], pElem, currentLevel);
    }

    public boolean isEmpty() {
        for (int i = 0; i < head.next.length; i++) {
            if(head.next[i] != null) return false;
        }
        return true;
    }

    public void delete(int pElem) {
        if (this.search(pElem)) {
            recDelete(head, pElem, this.currentLevel - 1);
            total--;
        }
    }

    private void recDelete(SkipNode head, int pElem, int currentLevel) {
        while(currentLevel > 0 && head.next[currentLevel] == null) currentLevel--;
        if (currentLevel < 0 || head.next[0] == null) return;

        SkipNode node = head.next[currentLevel];
        if(node.elem >= pElem) {
            if(node.elem == pElem) {
                head.next[currentLevel] = node.next[currentLevel];
                if(currentLevel==0) return;
            }
            recDelete(head,pElem,currentLevel-1);
        } else recDelete(head.next[currentLevel],pElem,currentLevel);
    }

    @Override
    public String toString() {
        if(isEmpty()) return "[]";

        SkipNode node;
        String str = "[";

        str += head.elem +", ";
        for(node = head.next[0]; node.next[0] != null; node = node.next[0])
            str += node.elem+", ";

        return str + node.elem + "]";
    }

    private static class SkipNode {
        public int elem;
        public SkipNode[] next;

        /**
         * @param pVal - Recebe o elemento dados que será armazenado
         * @param pLev - Número de nós que serão criados (5 a 30)
         */
        public SkipNode(int pVal, int pLev) {
            elem = pVal;
            next = new SkipNode[pLev];
        }
    }
}
