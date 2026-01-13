package n1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: c, reason: collision with root package name */
    public static final a f3580c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final c0 f3581d = new c0();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f3582a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3583b;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ c0(int i5, boolean z4, v3.h hVar) {
        this(i5, z4);
    }

    public final int a() {
        return this.f3583b;
    }

    public final boolean b() {
        return this.f3582a;
    }

    public final c0 c(c0 c0Var) {
        return c0Var == null ? this : c0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f3582a == c0Var.f3582a && h.g(this.f3583b, c0Var.f3583b);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f3582a) * 31) + h.h(this.f3583b);
    }

    public String toString() {
        return "PlatformParagraphStyle(includeFontPadding=" + this.f3582a + ", emojiSupportMatch=" + ((Object) h.i(this.f3583b)) + ')';
    }

    public c0(boolean z4) {
        this.f3582a = z4;
        this.f3583b = h.f3623b.b();
    }

    private c0(int i5, boolean z4) {
        this.f3582a = z4;
        this.f3583b = i5;
    }

    public c0() {
        this(h.f3623b.b(), false, null);
    }
}
