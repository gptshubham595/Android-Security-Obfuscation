package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h extends b {

    /* renamed from: d, reason: collision with root package name */
    public static final a f631d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    public static final int f632e = 8;

    /* renamed from: f, reason: collision with root package name */
    private static h f633f;

    /* renamed from: c, reason: collision with root package name */
    private BreakIterator f634c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final h a(Locale locale) {
            if (h.f633f == null) {
                h.f633f = new h(locale, null);
            }
            h hVar = h.f633f;
            v3.n.c(hVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
            return hVar;
        }

        private a() {
        }
    }

    public /* synthetic */ h(Locale locale, v3.h hVar) {
        this(locale);
    }

    private final boolean i(int i5) {
        if (i5 <= 0 || !j(i5 - 1)) {
            return false;
        }
        return i5 == d().length() || !j(i5);
    }

    private final boolean j(int i5) {
        if (i5 < 0 || i5 >= d().length()) {
            return false;
        }
        return Character.isLetterOrDigit(d().codePointAt(i5));
    }

    private final boolean k(int i5) {
        if (j(i5)) {
            return i5 == 0 || !j(i5 - 1);
        }
        return false;
    }

    private final void l(Locale locale) {
        this.f634c = BreakIterator.getWordInstance(locale);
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
        while (i5 > 0 && !j(i5 - 1) && !i(i5)) {
            BreakIterator breakIterator = this.f634c;
            if (breakIterator == null) {
                v3.n.o("impl");
                breakIterator = null;
            }
            i5 = breakIterator.preceding(i5);
            if (i5 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f634c;
        if (breakIterator2 == null) {
            v3.n.o("impl");
            breakIterator2 = null;
        }
        int iPreceding = breakIterator2.preceding(i5);
        if (iPreceding == -1 || !k(iPreceding)) {
            return null;
        }
        return c(iPreceding, i5);
    }

    @Override // androidx.compose.ui.platform.g
    public int[] b(int i5) {
        if (d().length() <= 0 || i5 >= d().length()) {
            return null;
        }
        if (i5 < 0) {
            i5 = 0;
        }
        while (!j(i5) && !k(i5)) {
            BreakIterator breakIterator = this.f634c;
            if (breakIterator == null) {
                v3.n.o("impl");
                breakIterator = null;
            }
            i5 = breakIterator.following(i5);
            if (i5 == -1) {
                return null;
            }
        }
        BreakIterator breakIterator2 = this.f634c;
        if (breakIterator2 == null) {
            v3.n.o("impl");
            breakIterator2 = null;
        }
        int iFollowing = breakIterator2.following(i5);
        if (iFollowing == -1 || !i(iFollowing)) {
            return null;
        }
        return c(i5, iFollowing);
    }

    @Override // androidx.compose.ui.platform.b
    public void e(String str) {
        super.e(str);
        BreakIterator breakIterator = this.f634c;
        if (breakIterator == null) {
            v3.n.o("impl");
            breakIterator = null;
        }
        breakIterator.setText(str);
    }

    private h(Locale locale) {
        l(locale);
    }
}
