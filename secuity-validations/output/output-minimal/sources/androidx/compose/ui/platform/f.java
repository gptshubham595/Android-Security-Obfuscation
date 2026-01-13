package androidx.compose.ui.platform;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f extends b {

    /* renamed from: c, reason: collision with root package name */
    public static final a f621c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    public static final int f622d = 8;

    /* renamed from: e, reason: collision with root package name */
    private static f f623e;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final f a() {
            if (f.f623e == null) {
                f.f623e = new f(null);
            }
            f fVar = f.f623e;
            v3.n.c(fVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
            return fVar;
        }

        private a() {
        }
    }

    public /* synthetic */ f(v3.h hVar) {
        this();
    }

    private final boolean i(int i5) {
        if (i5 <= 0 || d().charAt(i5 - 1) == '\n') {
            return false;
        }
        return i5 == d().length() || d().charAt(i5) == '\n';
    }

    private final boolean j(int i5) {
        if (d().charAt(i5) != '\n') {
            return i5 == 0 || d().charAt(i5 - 1) == '\n';
        }
        return false;
    }

    @Override // androidx.compose.ui.platform.g
    public int[] a(int i5) {
        int length = d().length();
        if (length <= 0 || i5 <= 0) {
            return null;
        }
        if (i5 > length) {
            i5 = length;
        }
        while (i5 > 0 && d().charAt(i5 - 1) == '\n' && !i(i5)) {
            i5--;
        }
        if (i5 <= 0) {
            return null;
        }
        int i6 = i5 - 1;
        while (i6 > 0 && !j(i6)) {
            i6--;
        }
        return c(i6, i5);
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i5) {
        int length = d().length();
        if (length <= 0 || i5 >= length) {
            return null;
        }
        if (i5 < 0) {
            i5 = 0;
        }
        while (i5 < length && d().charAt(i5) == '\n' && !j(i5)) {
            i5++;
        }
        if (i5 >= length) {
            return null;
        }
        int i6 = i5 + 1;
        while (i6 < length && !i(i6)) {
            i6++;
        }
        return c(i5, i6);
    }

    private f() {
    }
}
