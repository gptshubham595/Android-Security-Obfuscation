package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
abstract /* synthetic */ class n4 {
    public static final f0.a0 a() {
        return new f0.a0();
    }

    public static final v1 b(Object obj, j4 j4Var) {
        return o4.a(obj, j4Var);
    }

    public static /* synthetic */ v1 c(Object obj, j4 j4Var, int i5, Object obj2) {
        if ((i5 & 2) != 0) {
            j4Var = k4.i();
        }
        return k4.d(obj, j4Var);
    }

    public static final t4 d(Object obj, l lVar, int i5) {
        if (v.L()) {
            v.U(-1058319986, i5, -1, "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:335)");
        }
        Object objJ = lVar.j();
        if (objJ == l.f5366a.a()) {
            objJ = c(obj, null, 2, null);
            lVar.A(objJ);
        }
        v1 v1Var = (v1) objJ;
        v1Var.setValue(obj);
        if (v.L()) {
            v.T();
        }
        return v1Var;
    }
}
