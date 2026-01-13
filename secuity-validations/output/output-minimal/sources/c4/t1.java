package c4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class t1 extends d0 {
    public abstract t1 C();

    protected final String D() {
        t1 t1VarC;
        t1 t1VarC2 = s0.c();
        if (this == t1VarC2) {
            return "Dispatchers.Main";
        }
        try {
            t1VarC = t1VarC2.C();
        } catch (UnsupportedOperationException unused) {
            t1VarC = null;
        }
        if (this == t1VarC) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // c4.d0
    public d0 v(int i5, String str) {
        h4.l.a(i5);
        return h4.l.b(this, str);
    }
}
