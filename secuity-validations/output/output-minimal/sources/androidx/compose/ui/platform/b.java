package androidx.compose.ui.platform;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b implements g {

    /* renamed from: a, reason: collision with root package name */
    protected String f550a;

    /* renamed from: b, reason: collision with root package name */
    private final int[] f551b = new int[2];

    protected final int[] c(int i5, int i6) {
        if (i5 < 0 || i6 < 0 || i5 == i6) {
            return null;
        }
        int[] iArr = this.f551b;
        iArr[0] = i5;
        iArr[1] = i6;
        return iArr;
    }

    protected final String d() {
        String str = this.f550a;
        if (str != null) {
            return str;
        }
        v3.n.o("text");
        return null;
    }

    public void e(String str) {
        f(str);
    }

    protected final void f(String str) {
        this.f550a = str;
    }
}
