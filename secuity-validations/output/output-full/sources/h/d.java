package h;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends e implements Iterator {

    /* renamed from: d, reason: collision with root package name */
    public c f1330d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1331e = true;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f1332f;

    public d(a aVar) {
        this.f1332f = aVar;
    }

    @Override // h.e
    public final void a(c cVar) {
        c cVar2 = this.f1330d;
        if (cVar == cVar2) {
            c cVar3 = cVar2.f1329g;
            this.f1330d = cVar3;
            this.f1331e = cVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f1331e) {
            return this.f1332f.f1318d != null;
        }
        c cVar = this.f1330d;
        return (cVar == null || cVar.f1328f == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f1331e) {
            this.f1331e = false;
            this.f1330d = this.f1332f.f1318d;
        } else {
            c cVar = this.f1330d;
            this.f1330d = cVar != null ? cVar.f1328f : null;
        }
        return this.f1330d;
    }
}
