package a0;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends a {

    /* renamed from: g, reason: collision with root package name */
    public final g f3g;

    /* renamed from: h, reason: collision with root package name */
    public Object f4h;

    public b(g gVar, Object obj, Object obj2) {
        super(0, obj, obj2);
        this.f3g = gVar;
        this.f4h = obj2;
    }

    @Override // a0.a, java.util.Map.Entry
    public final Object getValue() {
        return this.f4h;
    }

    @Override // a0.a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f4h;
        this.f4h = obj;
        e eVar = this.f3g.f17d;
        d0.i iVar = eVar.f11g;
        Object obj3 = this.f1e;
        if (!iVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z4 = eVar.f10f;
        if (!z4) {
            iVar.put(obj3, obj);
        } else {
            if (!z4) {
                throw new NoSuchElementException();
            }
            o oVar = eVar.f8d[eVar.f9e];
            Object obj4 = oVar.f30d[oVar.f32f];
            iVar.put(obj3, obj);
            eVar.c(obj4 != null ? obj4.hashCode() : 0, iVar.f1026e, obj4, 0);
        }
        eVar.f14j = iVar.f1028g;
        return obj2;
    }
}
