package androidx.compose.ui.platform;

import java.text.BreakIterator;
import java.util.Locale;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class c extends b {

    /* renamed from: d, reason: collision with root package name */
    public static final a f562d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    public static final int f563e = 8;

    /* renamed from: f, reason: collision with root package name */
    private static c f564f;

    /* renamed from: c, reason: collision with root package name */
    private BreakIterator f565c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final c a(Locale locale) {
            if (c.f564f == null) {
                c.f564f = new c(locale, null);
            }
            c cVar = c.f564f;
            v3.n.c(cVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
            return cVar;
        }

        private a() {
        }
    }

    public /* synthetic */ c(Locale locale, v3.h hVar) {
        this(locale);
    }

    private final void i(Locale locale) {
        this.f565c = BreakIterator.getCharacterInstance(locale);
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
        do {
            BreakIterator breakIterator = this.f565c;
            if (breakIterator == null) {
                v3.n.o("impl");
                breakIterator = null;
            }
            if (breakIterator.isBoundary(i5)) {
                BreakIterator breakIterator2 = this.f565c;
                if (breakIterator2 == null) {
                    v3.n.o("impl");
                    breakIterator2 = null;
                }
                int iPreceding = breakIterator2.preceding(i5);
                if (iPreceding == -1) {
                    return null;
                }
                return c(iPreceding, i5);
            }
            BreakIterator breakIterator3 = this.f565c;
            if (breakIterator3 == null) {
                v3.n.o("impl");
                breakIterator3 = null;
            }
            i5 = breakIterator3.preceding(i5);
        } while (i5 != -1);
        return null;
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
        do {
            BreakIterator breakIterator = this.f565c;
            if (breakIterator == null) {
                v3.n.o("impl");
                breakIterator = null;
            }
            if (breakIterator.isBoundary(i5)) {
                BreakIterator breakIterator2 = this.f565c;
                if (breakIterator2 == null) {
                    v3.n.o("impl");
                    breakIterator2 = null;
                }
                int iFollowing = breakIterator2.following(i5);
                if (iFollowing == -1) {
                    return null;
                }
                return c(i5, iFollowing);
            }
            BreakIterator breakIterator3 = this.f565c;
            if (breakIterator3 == null) {
                v3.n.o("impl");
                breakIterator3 = null;
            }
            i5 = breakIterator3.following(i5);
        } while (i5 != -1);
        return null;
    }

    @Override // androidx.compose.ui.platform.b
    public void e(String str) {
        super.e(str);
        BreakIterator breakIterator = this.f565c;
        if (breakIterator == null) {
            v3.n.o("impl");
            breakIterator = null;
        }
        breakIterator.setText(str);
    }

    private c(Locale locale) {
        i(locale);
    }
}
