package org.example;

import java.util.ArrayList;
import java.util.Collections;

/**
 * ArrayList'i genişleten ancak tekrar eden elemanları tutmayan özel liste sınıfı.
 * Tekrar eden elemanlar eklenmeye çalışıldığında bunlar görmezden gelinir.
 */
public class WorkintechList<E> extends ArrayList<E> {

    /**
     * Eleman ekler, ancak eleman zaten listede varsa eklenmez.
     * @param element eklenecek eleman
     * @return her zaman true döner (ArrayList uyumluluğu için)
     */
    @Override
    public boolean add(E element) {
        if (!this.contains(element)) {
            return super.add(element);
        }
        return true; // Eleman zaten var, ama method signature uyumluluğu için true döndür
    }

    /**
     * Listedeki tüm elemanları sıralar.
     * String elemanlar A'dan Z'ye, sayısal elemanlar küçükten büyüğe sıralanır.
     */
    @SuppressWarnings("unchecked")
    public void sort() {
        // Comparator kullanarak sıralama yap
        Collections.sort(this, (E o1, E o2) -> {
            if (o1 instanceof Comparable && o2 instanceof Comparable) {
                return ((Comparable<E>) o1).compareTo(o2);
            } else {
                return String.valueOf(o1).compareTo(String.valueOf(o2));
            }
        });
    }

    /**
     * Belirtilen elemanı listeden kaldırır ve sonrasında listeyi sıralar.
     * @param obj kaldırılacak eleman
     * @return eleman kaldırıldıysa true, bulunamadıysa false
     */
    @Override
    public boolean remove(Object obj) {
        boolean removed = super.remove(obj);
        if (removed) {
            sort();
        }
        return removed;
    }
}
