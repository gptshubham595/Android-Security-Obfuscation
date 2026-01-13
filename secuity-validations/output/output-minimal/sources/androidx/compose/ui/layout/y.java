package androidx.compose.ui.layout;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface y {

    /* renamed from: a, reason: collision with root package name */
    public static final a f444a = a.f445a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f445a = new a();

        /* renamed from: b, reason: collision with root package name */
        private static final y f446b;

        /* renamed from: c, reason: collision with root package name */
        private static final y f447c;

        /* renamed from: d, reason: collision with root package name */
        private static final y f448d;

        /* renamed from: e, reason: collision with root package name */
        private static final y f449e;

        /* renamed from: f, reason: collision with root package name */
        private static final y f450f;

        /* renamed from: g, reason: collision with root package name */
        private static final y f451g;

        /* renamed from: h, reason: collision with root package name */
        private static final y f452h;

        /* renamed from: i, reason: collision with root package name */
        private static final y f453i;

        /* renamed from: j, reason: collision with root package name */
        private static final y f454j;

        /* renamed from: k, reason: collision with root package name */
        private static final y f455k;

        /* renamed from: l, reason: collision with root package name */
        private static final y f456l;

        /* renamed from: m, reason: collision with root package name */
        private static final y f457m;

        /* renamed from: n, reason: collision with root package name */
        private static final y f458n;

        static {
            z zVar = new z("caption bar");
            f446b = zVar;
            z zVar2 = new z("display cutout");
            f447c = zVar2;
            z zVar3 = new z("ime");
            f448d = zVar3;
            z zVar4 = new z("mandatory system gestures");
            f449e = zVar4;
            z zVar5 = new z("navigation bars");
            f450f = zVar5;
            z zVar6 = new z("status bars");
            f451g = zVar6;
            f452h = new e("system bars", new y[]{zVar6, zVar5, zVar});
            z zVar7 = new z("system gestures");
            f453i = zVar7;
            z zVar8 = new z("tappable element");
            f454j = zVar8;
            z zVar9 = new z("waterfall");
            f455k = zVar9;
            f456l = new e("safe drawing", new y[]{zVar6, zVar5, zVar, zVar2, zVar3, zVar8});
            f457m = new e("safe gestures", new y[]{zVar4, zVar7, zVar8, zVar9});
            f458n = new e("safe content", new y[]{zVar6, zVar5, zVar, zVar3, zVar7, zVar4, zVar8, zVar2, zVar9});
        }

        private a() {
        }

        public final y a() {
            return f446b;
        }

        public final y b() {
            return f447c;
        }

        public final y c() {
            return f448d;
        }

        public final y d() {
            return f449e;
        }

        public final y e() {
            return f450f;
        }

        public final y f() {
            return f451g;
        }

        public final y g() {
            return f453i;
        }

        public final y h() {
            return f454j;
        }

        public final y i() {
            return f455k;
        }
    }

    n a();

    n b();
}
