package k1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    private final String f3074a;

    /* renamed from: b, reason: collision with root package name */
    private final u3.p f3075b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3076c;

    /* renamed from: d, reason: collision with root package name */
    private String f3077d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        public static final a f3078n = new a();

        a() {
            super(2);
        }

        @Override // u3.p
        public final Object f(Object obj, Object obj2) {
            return obj == null ? obj2 : obj;
        }
    }

    public a0(String str, u3.p pVar) {
        this.f3074a = str;
        this.f3075b = pVar;
    }

    public final String a() {
        return this.f3077d;
    }

    public final String b() {
        return this.f3074a;
    }

    public final boolean c() {
        return this.f3076c;
    }

    public final Object d(Object obj, Object obj2) {
        return this.f3075b.f(obj, obj2);
    }

    public final void e(b0 b0Var, z3.h hVar, Object obj) {
        b0Var.b(this, obj);
    }

    public String toString() {
        return "AccessibilityKey: " + this.f3074a;
    }

    public /* synthetic */ a0(String str, u3.p pVar, int i5, v3.h hVar) {
        this(str, (i5 & 2) != 0 ? a.f3078n : pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a0(String str, boolean z4) {
        this(str, (u3.p) null, 2, (v3.h) (0 == true ? 1 : 0));
        this.f3076c = z4;
    }

    public /* synthetic */ a0(String str, boolean z4, u3.p pVar, String str2, int i5, v3.h hVar) {
        this(str, z4, pVar, (i5 & 8) != 0 ? null : str2);
    }

    public a0(String str, boolean z4, u3.p pVar, String str2) {
        this(str, pVar);
        this.f3076c = z4;
        this.f3077d = str2;
    }
}
