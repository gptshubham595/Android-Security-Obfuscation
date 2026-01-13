package a0;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class i implements Iterator, w3.a {

    /* renamed from: m, reason: collision with root package name */
    private final g f24m;

    public i(f fVar) {
        u[] uVarArr = new u[8];
        for (int i5 = 0; i5 < 8; i5++) {
            uVarArr[i5] = new y(this);
        }
        this.f24m = new g(fVar, uVarArr);
    }

    @Override // java.util.Iterator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        return (Map.Entry) this.f24m.next();
    }

    public final void c(Object obj, Object obj2) {
        this.f24m.n(obj, obj2);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f24m.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f24m.remove();
    }
}
