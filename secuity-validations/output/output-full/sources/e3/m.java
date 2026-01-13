package e3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class m extends s {
    public static boolean Y(Iterable iterable, Object obj) {
        int iIndexOf;
        p3.g.e(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        if (!(iterable instanceof List)) {
            Iterator it = iterable.iterator();
            int i4 = 0;
            while (true) {
                if (!it.hasNext()) {
                    iIndexOf = -1;
                    break;
                }
                Object next = it.next();
                if (i4 < 0) {
                    n.U();
                    throw null;
                }
                if (p3.g.a(obj, next)) {
                    iIndexOf = i4;
                    break;
                }
                i4++;
            }
        } else {
            iIndexOf = ((List) iterable).indexOf(obj);
        }
        return iIndexOf >= 0;
    }

    public static Object Z(List list) {
        p3.g.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    public static Object a0(List list) {
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    public static final void b0(Iterable iterable, StringBuilder sb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, CharSequence charSequence4, o3.c cVar) {
        p3.g.e(iterable, "<this>");
        sb.append(charSequence2);
        int i4 = 0;
        for (Object obj : iterable) {
            i4++;
            if (i4 > 1) {
                sb.append(charSequence);
            }
            o1.b.e(sb, obj, cVar);
        }
        sb.append(charSequence3);
    }

    public static String c0(Collection collection, String str, String str2, String str3, o3.c cVar, int i4) {
        if ((i4 & 1) != 0) {
            str = ", ";
        }
        String str4 = str;
        String str5 = (i4 & 2) != 0 ? "" : str2;
        String str6 = (i4 & 4) != 0 ? "" : str3;
        if ((i4 & 32) != 0) {
            cVar = null;
        }
        p3.g.e(collection, "<this>");
        StringBuilder sb = new StringBuilder();
        b0(collection, sb, str4, str5, str6, "...", cVar);
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }

    public static Object d0(List list) {
        p3.g.e(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(n.S(list));
    }

    public static ArrayList e0(Collection collection, Object obj) {
        p3.g.e(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    public static ArrayList f0(Collection collection, List list) {
        p3.g.e(collection, "<this>");
        p3.g.e(list, "elements");
        ArrayList arrayList = new ArrayList(list.size() + collection.size());
        arrayList.addAll(collection);
        arrayList.addAll(list);
        return arrayList;
    }

    public static List g0(ArrayList arrayList, Comparator comparator) {
        p3.g.e(arrayList, "<this>");
        if (arrayList.size() <= 1) {
            return h0(arrayList);
        }
        Object[] array = arrayList.toArray(new Object[0]);
        p3.g.e(array, "<this>");
        if (array.length > 1) {
            Arrays.sort(array, comparator);
        }
        List listAsList = Arrays.asList(array);
        p3.g.d(listAsList, "asList(...)");
        return listAsList;
    }

    public static List h0(Iterable iterable) {
        ArrayList arrayList;
        p3.g.e(iterable, "<this>");
        boolean z4 = iterable instanceof Collection;
        u uVar = u.f1130d;
        if (z4) {
            Collection collection = (Collection) iterable;
            int size = collection.size();
            if (size == 0) {
                return uVar;
            }
            if (size != 1) {
                return new ArrayList(collection);
            }
            return r3.a.E(iterable instanceof List ? ((List) iterable).get(0) : iterable.iterator().next());
        }
        if (z4) {
            arrayList = new ArrayList((Collection) iterable);
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        int size2 = arrayList.size();
        return size2 != 0 ? size2 != 1 ? arrayList : r3.a.E(arrayList.get(0)) : uVar;
    }
}
