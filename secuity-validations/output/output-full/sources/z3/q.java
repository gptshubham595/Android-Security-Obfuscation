package z3;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class q implements w3.b0 {

    /* renamed from: d, reason: collision with root package name */
    public final a4.y f4043d;

    /* renamed from: e, reason: collision with root package name */
    public final long f4044e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f4045f;

    /* renamed from: g, reason: collision with root package name */
    public final w3.g f4046g;

    public q(a4.y yVar, long j4, Object obj, w3.g gVar) {
        this.f4043d = yVar;
        this.f4044e = j4;
        this.f4045f = obj;
        this.f4046g = gVar;
    }

    @Override // w3.b0
    public final void a() {
        a4.y yVar = this.f4043d;
        synchronized (yVar) {
            if (this.f4044e < yVar.o()) {
                return;
            }
            Object[] objArr = yVar.f114k;
            p3.g.b(objArr);
            long j4 = this.f4044e;
            if (objArr[((int) j4) & (objArr.length - 1)] != this) {
                return;
            }
            s.b(objArr, j4, s.f4054a);
            yVar.j();
        }
    }
}
