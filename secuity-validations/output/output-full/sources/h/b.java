package h;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b extends e implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public c f1323d;

    /* renamed from: e, reason: collision with root package name */
    public c f1324e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1325f;

    public b(c cVar, c cVar2, int i4) {
        this.f1325f = i4;
        this.f1323d = cVar2;
        this.f1324e = cVar;
    }

    @Override // h.e
    public final void a(c cVar) {
        c cVar2;
        c cVarB = null;
        if (this.f1323d == cVar && cVar == this.f1324e) {
            this.f1324e = null;
            this.f1323d = null;
        }
        c cVar3 = this.f1323d;
        if (cVar3 == cVar) {
            switch (this.f1325f) {
                case 0:
                    cVar2 = cVar3.f1329g;
                    break;
                default:
                    cVar2 = cVar3.f1328f;
                    break;
            }
            this.f1323d = cVar2;
        }
        c cVar4 = this.f1324e;
        if (cVar4 == cVar) {
            c cVar5 = this.f1323d;
            if (cVar4 != cVar5 && cVar5 != null) {
                cVarB = b(cVar4);
            }
            this.f1324e = cVarB;
        }
    }

    public final c b(c cVar) {
        switch (this.f1325f) {
            case 0:
                return cVar.f1328f;
            default:
                return cVar.f1329g;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1324e != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar = this.f1324e;
        c cVar2 = this.f1323d;
        this.f1324e = (cVar == cVar2 || cVar2 == null) ? null : b(cVar);
        return cVar;
    }
}
