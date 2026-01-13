package f4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: a, reason: collision with root package name */
    public static final h4.d0 f2263a = new h4.d0("NO_VALUE");

    public static final c c(v vVar, m3.g gVar, int i5, e4.a aVar) {
        return ((i5 == 0 || i5 == -3) && aVar == e4.a.f1940m) ? vVar : new g4.h(vVar, gVar, i5, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object[] objArr, long j5) {
        return objArr[((int) j5) & (objArr.length - 1)];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Object[] objArr, long j5, Object obj) {
        objArr[((int) j5) & (objArr.length - 1)] = obj;
    }
}
