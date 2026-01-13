package i;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    private int f2679a;

    /* renamed from: b, reason: collision with root package name */
    private final j.c f2680b;

    /* renamed from: c, reason: collision with root package name */
    private final j.b f2681c;

    /* renamed from: d, reason: collision with root package name */
    private int f2682d;

    /* renamed from: e, reason: collision with root package name */
    private int f2683e;

    /* renamed from: f, reason: collision with root package name */
    private int f2684f;

    /* renamed from: g, reason: collision with root package name */
    private int f2685g;

    /* renamed from: h, reason: collision with root package name */
    private int f2686h;

    /* renamed from: i, reason: collision with root package name */
    private int f2687i;

    public x(int i5) {
        this.f2679a = i5;
        if (!(i5 > 0)) {
            j.d.a("maxSize <= 0");
        }
        this.f2680b = new j.c(0, 0.75f);
        this.f2681c = new j.b();
    }

    private final int f(Object obj, Object obj2) {
        int iG = g(obj, obj2);
        if (!(iG >= 0)) {
            j.d.b("Negative size: " + obj + '=' + obj2);
        }
        return iG;
    }

    protected Object a(Object obj) {
        v3.n.e(obj, "key");
        return null;
    }

    protected void b(boolean z4, Object obj, Object obj2, Object obj3) {
        v3.n.e(obj, "key");
        v3.n.e(obj2, "oldValue");
    }

    public final Object c(Object obj) {
        Object objD;
        v3.n.e(obj, "key");
        synchronized (this.f2681c) {
            Object objA = this.f2680b.a(obj);
            if (objA != null) {
                this.f2686h++;
                return objA;
            }
            this.f2687i++;
            Object objA2 = a(obj);
            if (objA2 == null) {
                return null;
            }
            synchronized (this.f2681c) {
                try {
                    this.f2684f++;
                    objD = this.f2680b.d(obj, objA2);
                    if (objD != null) {
                        this.f2680b.d(obj, objD);
                    } else {
                        this.f2682d += f(obj, objA2);
                        i3.x xVar = i3.x.f2830a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objD != null) {
                b(false, obj, objA2, objD);
                return objD;
            }
            h(this.f2679a);
            return objA2;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object objD;
        v3.n.e(obj, "key");
        v3.n.e(obj2, "value");
        synchronized (this.f2681c) {
            try {
                this.f2683e++;
                this.f2682d += f(obj, obj2);
                objD = this.f2680b.d(obj, obj2);
                if (objD != null) {
                    this.f2682d -= f(obj, objD);
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objD != null) {
            b(false, obj, objD, obj2);
        }
        h(this.f2679a);
        return objD;
    }

    public final Object e(Object obj) {
        Object objE;
        v3.n.e(obj, "key");
        synchronized (this.f2681c) {
            try {
                objE = this.f2680b.e(obj);
                if (objE != null) {
                    this.f2682d -= f(obj, objE);
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objE != null) {
            b(false, obj, objE, null);
        }
        return objE;
    }

    protected int g(Object obj, Object obj2) {
        v3.n.e(obj, "key");
        v3.n.e(obj2, "value");
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(int r7) {
        /*
            r6 = this;
        L0:
            j.b r0 = r6.f2681c
            monitor-enter(r0)
            int r1 = r6.f2682d     // Catch: java.lang.Throwable -> L15
            r2 = 1
            if (r1 < 0) goto L19
            j.c r1 = r6.f2680b     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L17
            int r1 = r6.f2682d     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L19
            goto L17
        L15:
            r7 = move-exception
            goto L63
        L17:
            r1 = r2
            goto L1a
        L19:
            r1 = 0
        L1a:
            if (r1 != 0) goto L21
            java.lang.String r1 = "LruCache.sizeOf() is reporting inconsistent results!"
            j.d.b(r1)     // Catch: java.lang.Throwable -> L15
        L21:
            int r1 = r6.f2682d     // Catch: java.lang.Throwable -> L15
            if (r1 <= r7) goto L61
            j.c r1 = r6.f2680b     // Catch: java.lang.Throwable -> L15
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L2e
            goto L61
        L2e:
            j.c r1 = r6.f2680b     // Catch: java.lang.Throwable -> L15
            java.util.Set r1 = r1.b()     // Catch: java.lang.Throwable -> L15
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = j3.q.G(r1)     // Catch: java.lang.Throwable -> L15
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L15
            if (r1 != 0) goto L40
            monitor-exit(r0)
            return
        L40:
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L15
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L15
            j.c r4 = r6.f2680b     // Catch: java.lang.Throwable -> L15
            r4.e(r3)     // Catch: java.lang.Throwable -> L15
            int r4 = r6.f2682d     // Catch: java.lang.Throwable -> L15
            int r5 = r6.f(r3, r1)     // Catch: java.lang.Throwable -> L15
            int r4 = r4 - r5
            r6.f2682d = r4     // Catch: java.lang.Throwable -> L15
            int r4 = r6.f2685g     // Catch: java.lang.Throwable -> L15
            int r4 = r4 + r2
            r6.f2685g = r4     // Catch: java.lang.Throwable -> L15
            monitor-exit(r0)
            r0 = 0
            r6.b(r2, r3, r1, r0)
            goto L0
        L61:
            monitor-exit(r0)
            return
        L63:
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: i.x.h(int):void");
    }

    public String toString() {
        String str;
        synchronized (this.f2681c) {
            try {
                int i5 = this.f2686h;
                int i6 = this.f2687i + i5;
                str = "LruCache[maxSize=" + this.f2679a + ",hits=" + this.f2686h + ",misses=" + this.f2687i + ",hitRate=" + (i6 != 0 ? (i5 * 100) / i6 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
