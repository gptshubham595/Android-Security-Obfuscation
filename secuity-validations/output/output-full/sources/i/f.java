package i;

import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class f extends o0 implements Map {

    /* renamed from: g, reason: collision with root package name */
    public a f1496g;

    /* renamed from: h, reason: collision with root package name */
    public c f1497h;

    /* renamed from: i, reason: collision with root package name */
    public e f1498i;

    @Override // java.util.Map
    public final Set entrySet() {
        a aVar = this.f1496g;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f1496g = aVar2;
        return aVar2;
    }

    public final boolean i(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean j(Collection collection) {
        int i4 = this.f1558f;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i4 != this.f1558f;
    }

    @Override // java.util.Map
    public final Set keySet() {
        c cVar = this.f1497h;
        if (cVar != null) {
            return cVar;
        }
        c cVar2 = new c(this);
        this.f1497h = cVar2;
        return cVar2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        int size = map.size() + this.f1558f;
        int i4 = this.f1558f;
        int[] iArr = this.f1556d;
        if (iArr.length < size) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, size);
            p3.g.d(iArrCopyOf, "copyOf(...)");
            this.f1556d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f1557e, size * 2);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            this.f1557e = objArrCopyOf;
        }
        if (this.f1558f != i4) {
            throw new ConcurrentModificationException();
        }
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        e eVar = this.f1498i;
        if (eVar != null) {
            return eVar;
        }
        e eVar2 = new e(this);
        this.f1498i = eVar2;
        return eVar2;
    }
}
