import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.Collection;
import java.util.Map ;

public class MaSet<E> implements Set<E> {
    private HashMap<E, Boolean> map = new HashMap<>();
    /*
    * input:none
    * output:the number of elements in this set
    * side effect:none
    */
    @Override public int size() { return map.size(); }

    /*
     * input:none
     * output:true if this set has no elements, false otherwise
     * side effect:none
     */
    @Override public boolean isEmpty() { return map.isEmpty(); }

    /*
     * input: any type of o
     * output:true if o is an elements of this set, false otherwise
     * side effect:none
     */
    @Override public boolean contains(Object o) { return map.containsKey(o); }

    /*
     * input: e
     * output: true if e was not already in this set, false if e was already added
     * side effect: e is added to this set if it was not added yet
     */
    @Override public boolean add(E e) {
        if (!map.containsKey(e)) {
            map.put(e, true);
        }else{
            return false;
        }
        return true; }

    /*
     * input: o
     * output: true if o was in this set, false if o was not in this set
     * side effect: if o was in the set, o was removed
     */
    @Override public boolean remove(Object o) {
        if(map.containsKey(o)){
            return map.remove(o);
        }else return false;
    }

    /*
     * input:none
     * output:none
     * side effect: all elements are removed
     */
    @Override public void clear() { map.clear(); }

    /*
     * input:none
     * output:  an iterator over the elements of this set
     * side effect: none by itself
     */
    @Override public Iterator<E> iterator() { return map.keySet().iterator(); }

    /*
     * input: a collection of any type
     * output: true if every element of c is in this set (this ⊇ c),
     *         false otherwise
     * side effect: none
     */
    @Override public boolean containsAll(Collection<?> c) {
        for ( Object x : c) {
            if(!map.containsKey(x)){
                return false;
            }
        }
        return true;
    }

    /*
     * input: a collection whose elements are E or a subtype of E
     * output: true if this set changed (at least one new element was added),
     *         false otherwise
     * side effect: every element of c not already in this set is added
     *              (this ← this ∪ c)
     */
    @Override public boolean addAll(Collection<? extends E> c) {
        boolean changed = false;
        for ( E x : c){
            if(add(x)){
                changed = true;
            }
        }
        return changed;
    }

    /*
     * input: a collection of any type
     * output: true if this set changed (at least one element was removed),
     *         false otherwise
     * side effect: every element of this set that is also in c is removed
     *              (this ← this − c)
     */
    @Override public boolean removeAll(Collection<?> c) {
        boolean changed = false;
        for( Object x : c){
            if(remove(x)){
                changed = true;
            }
        }
        return changed;
    }

    /*
     * input: a collection of any type
     * output: true if this set changed (at least one element was removed),
     *         false otherwise
     * side effect: every element of this set that is not in c is removed
     *              (this ← this ∩ c)
     */
    @Override public boolean retainAll(Collection<?> c) {
        boolean changed = false;
        Iterator<E> it = map.keySet().iterator();
        while(it.hasNext()){
            if ( !c.contains(it.next())){
                it.remove();
                changed = true;
            }
        }
        return changed;
    }

    /*
     * input: none
     * output: an array containing all elements in this set
     * side effect: none
     */
    @Override public Object[] toArray() { return map.keySet().toArray(); }

    /*
     * input: an array a into which the elements of this set are to be stored
     * output: an array containing all elements in this set
     * side effect: if a is large enough, elements are stored in a (and a[size()] is set to null if a.length > size())
     */
    @Override public <T> T[] toArray(T[] a) { return map.keySet().toArray(a); }

    /*
     * input: any object o
     * output: true if o is a Set of the same size containing all elements of this set, false otherwise
     * side effect: none
     */
    @Override public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Set<?> that)) return false;
        return size() == that.size() && containsAll(that);
    }

    /*
     * input: none
     * output: the hash code value for this set (sum of hash codes of its elements)
     * side effect: none
     */
    @Override public int hashCode(){
        int h = 0;
        for( E x : this){
            h += java.util.Objects.hashCode(x);
        }return h;
    }

    /*
     * input: none
     * output: a string representation of this set
     * side effect: none
     */
    @Override public String toString() {
        return map.keySet().toString();
    }
}
