package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class t1 {

    /* renamed from: a, reason: collision with root package name */
    public final f0.z f519a;

    /* renamed from: b, reason: collision with root package name */
    public final f f520b = f.f363o;

    /* renamed from: c, reason: collision with root package name */
    public final f f521c = f.f364p;

    /* renamed from: d, reason: collision with root package name */
    public final f f522d = f.f365q;

    /* renamed from: e, reason: collision with root package name */
    public final f f523e = f.f359k;

    /* renamed from: f, reason: collision with root package name */
    public final f f524f = f.f360l;

    /* renamed from: g, reason: collision with root package name */
    public final f f525g = f.f361m;

    /* renamed from: h, reason: collision with root package name */
    public final f f526h = f.f362n;

    public t1(c1.s sVar) {
        this.f519a = new f0.z(sVar);
    }

    public final void a(s1 s1Var, o3.c cVar, o3.a aVar) {
        Object obj;
        f0.y yVar;
        f0.z zVar = this.f519a;
        synchronized (zVar.f1246g) {
            x.e eVar = zVar.f1245f;
            Object[] objArr = eVar.f3741d;
            int i4 = eVar.f3743f;
            int i5 = 0;
            while (true) {
                if (i5 >= i4) {
                    obj = null;
                    break;
                }
                obj = objArr[i5];
                if (((f0.y) obj).f1228a == cVar) {
                    break;
                } else {
                    i5++;
                }
            }
            yVar = (f0.y) obj;
            if (yVar == null) {
                p3.g.c(cVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                p3.q.b(1, cVar);
                yVar = new f0.y(cVar);
                eVar.b(yVar);
            }
        }
        f0.y yVar2 = zVar.f1248i;
        long j4 = zVar.f1249j;
        if (j4 != -1 && j4 != d0.k.b()) {
            v.n1.a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j4 + "), currentThread={id=" + d0.k.b() + ", name=" + Thread.currentThread().getName() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        }
        try {
            zVar.f1248i = yVar;
            zVar.f1249j = d0.k.b();
            yVar.a(s1Var, zVar.f1244e, aVar);
        } finally {
            zVar.f1248i = yVar2;
            zVar.f1249j = j4;
        }
    }
}
