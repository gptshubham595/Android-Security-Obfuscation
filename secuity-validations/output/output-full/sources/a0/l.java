package a0;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l extends e3.a {

    /* renamed from: d, reason: collision with root package name */
    public final c f22d;

    public l(c cVar) {
        this.f22d = cVar;
    }

    @Override // e3.a
    public final int a() {
        c cVar = this.f22d;
        cVar.getClass();
        return cVar.f7e;
    }

    @Override // e3.a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f22d.containsValue(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        n nVar = this.f22d.f6d;
        o[] oVarArr = new o[8];
        for (int i4 = 0; i4 < 8; i4++) {
            oVarArr[i4] = new p(2);
        }
        return new k(nVar, oVarArr);
    }
}
