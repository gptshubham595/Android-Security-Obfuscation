package a0;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j extends e3.i {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20d;

    /* renamed from: e, reason: collision with root package name */
    public final c f21e;

    public /* synthetic */ j(c cVar, int i4) {
        this.f20d = i4;
        this.f21e = cVar;
    }

    @Override // e3.a
    public final int a() {
        switch (this.f20d) {
            case 0:
                c cVar = this.f21e;
                cVar.getClass();
                return cVar.f7e;
            default:
                c cVar2 = this.f21e;
                cVar2.getClass();
                return cVar2.f7e;
        }
    }

    @Override // e3.a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f20d) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                c cVar = this.f21e;
                Object obj2 = cVar.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && cVar.containsKey(entry.getKey());
            default:
                return this.f21e.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f20d) {
            case 0:
                n nVar = this.f21e.f6d;
                o[] oVarArr = new o[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    oVarArr[i4] = new p(0);
                }
                return new k(nVar, oVarArr);
            default:
                n nVar2 = this.f21e.f6d;
                o[] oVarArr2 = new o[8];
                for (int i5 = 0; i5 < 8; i5++) {
                    oVarArr2[i5] = new p(1);
                }
                return new k(nVar2, oVarArr2);
        }
    }
}
