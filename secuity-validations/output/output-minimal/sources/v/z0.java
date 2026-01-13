package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class z0 {

    /* renamed from: a, reason: collision with root package name */
    private static final w0 f5574a = new w0();

    public static final void a(Object obj, u3.l lVar, l lVar2, int i5) {
        if (v.L()) {
            v.U(-1371986847, i5, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:153)");
        }
        boolean zL = lVar2.L(obj);
        Object objJ = lVar2.j();
        if (zL || objJ == l.f5366a.a()) {
            objJ = new u0(lVar);
            lVar2.A(objJ);
        }
        if (v.L()) {
            v.T();
        }
    }

    public static final void b(Object obj, u3.p pVar, l lVar, int i5) {
        if (v.L()) {
            v.U(1179185413, i5, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:341)");
        }
        m3.g gVarP = lVar.p();
        boolean zL = lVar.L(obj);
        Object objJ = lVar.j();
        if (zL || objJ == l.f5366a.a()) {
            objJ = new k1(gVarP, pVar);
            lVar.A(objJ);
        }
        if (v.L()) {
            v.T();
        }
    }

    public static final void c(u3.a aVar, l lVar, int i5) {
        if (v.L()) {
            v.U(-1288466761, i5, -1, "androidx.compose.runtime.SideEffect (Effects.kt:51)");
        }
        lVar.P(aVar);
        if (v.L()) {
            v.T();
        }
    }
}
