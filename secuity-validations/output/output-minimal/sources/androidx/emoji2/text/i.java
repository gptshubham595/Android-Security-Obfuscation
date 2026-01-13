package androidx.emoji2.text;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import androidx.emoji2.text.f;
import androidx.emoji2.text.n;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    private final f.j f1029a;

    /* renamed from: b, reason: collision with root package name */
    private final n f1030b;

    /* renamed from: c, reason: collision with root package name */
    private f.e f1031c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f1032d;

    /* renamed from: e, reason: collision with root package name */
    private final int[] f1033e;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class a implements b {

        /* renamed from: a, reason: collision with root package name */
        public q f1034a;

        /* renamed from: b, reason: collision with root package name */
        private final f.j f1035b;

        a(q qVar, f.j jVar) {
            this.f1034a = qVar;
            this.f1035b = jVar;
        }

        @Override // androidx.emoji2.text.i.b
        public boolean b(CharSequence charSequence, int i5, int i6, o oVar) {
            if (oVar.k()) {
                return true;
            }
            if (this.f1034a == null) {
                this.f1034a = new q(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.f1034a.setSpan(this.f1035b.a(oVar), i5, i6, 33);
            return true;
        }

        @Override // androidx.emoji2.text.i.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public q a() {
            return this.f1034a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private interface b {
        Object a();

        boolean b(CharSequence charSequence, int i5, int i6, o oVar);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d {

        /* renamed from: a, reason: collision with root package name */
        private int f1037a = 1;

        /* renamed from: b, reason: collision with root package name */
        private final n.a f1038b;

        /* renamed from: c, reason: collision with root package name */
        private n.a f1039c;

        /* renamed from: d, reason: collision with root package name */
        private n.a f1040d;

        /* renamed from: e, reason: collision with root package name */
        private int f1041e;

        /* renamed from: f, reason: collision with root package name */
        private int f1042f;

        /* renamed from: g, reason: collision with root package name */
        private final boolean f1043g;

        /* renamed from: h, reason: collision with root package name */
        private final int[] f1044h;

        d(n.a aVar, boolean z4, int[] iArr) {
            this.f1038b = aVar;
            this.f1039c = aVar;
            this.f1043g = z4;
            this.f1044h = iArr;
        }

        private static boolean d(int i5) {
            return i5 == 65039;
        }

        private static boolean f(int i5) {
            return i5 == 65038;
        }

        private int g() {
            this.f1037a = 1;
            this.f1039c = this.f1038b;
            this.f1042f = 0;
            return 1;
        }

        private boolean h() {
            if (this.f1039c.b().j() || d(this.f1041e)) {
                return true;
            }
            if (this.f1043g) {
                if (this.f1044h == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.f1044h, this.f1039c.b().b(0)) < 0) {
                    return true;
                }
            }
            return false;
        }

        int a(int i5) {
            n.a aVarA = this.f1039c.a(i5);
            int iG = 2;
            if (this.f1037a != 2) {
                if (aVarA == null) {
                    iG = g();
                } else {
                    this.f1037a = 2;
                    this.f1039c = aVarA;
                    this.f1042f = 1;
                }
            } else if (aVarA != null) {
                this.f1039c = aVarA;
                this.f1042f++;
            } else if (f(i5)) {
                iG = g();
            } else if (!d(i5)) {
                if (this.f1039c.b() != null) {
                    iG = 3;
                    if (this.f1042f != 1 || h()) {
                        this.f1040d = this.f1039c;
                        g();
                    } else {
                        iG = g();
                    }
                } else {
                    iG = g();
                }
            }
            this.f1041e = i5;
            return iG;
        }

        o b() {
            return this.f1039c.b();
        }

        o c() {
            return this.f1040d.b();
        }

        boolean e() {
            if (this.f1037a != 2 || this.f1039c.b() == null) {
                return false;
            }
            return this.f1042f > 1 || h();
        }
    }

    i(n nVar, f.j jVar, f.e eVar, boolean z4, int[] iArr, Set set) {
        this.f1029a = jVar;
        this.f1030b = nVar;
        this.f1031c = eVar;
        this.f1032d = z4;
        this.f1033e = iArr;
        b(set);
    }

    private boolean a(CharSequence charSequence, int i5, int i6, o oVar) {
        if (oVar.d() == 0) {
            oVar.m(this.f1031c.a(charSequence, i5, i6, oVar.h()));
        }
        return oVar.d() == 2;
    }

    private void b(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            d(str, 0, str.length(), 1, true, new c(str));
        }
    }

    private Object d(CharSequence charSequence, int i5, int i6, int i7, boolean z4, b bVar) {
        int iCharCount;
        d dVar = new d(this.f1030b.f(), this.f1032d, this.f1033e);
        int i8 = 0;
        boolean zB = true;
        int iCodePointAt = Character.codePointAt(charSequence, i5);
        loop0: while (true) {
            iCharCount = i5;
            while (i5 < i6 && i8 < i7 && zB) {
                int iA = dVar.a(iCodePointAt);
                if (iA == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i6) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i5 = iCharCount;
                } else if (iA == 2) {
                    i5 += Character.charCount(iCodePointAt);
                    if (i5 < i6) {
                        iCodePointAt = Character.codePointAt(charSequence, i5);
                    }
                } else if (iA == 3) {
                    if (z4 || !a(charSequence, iCharCount, i5, dVar.c())) {
                        zB = bVar.b(charSequence, iCharCount, i5, dVar.c());
                        i8++;
                    }
                }
            }
            break loop0;
        }
        if (dVar.e() && i8 < i7 && zB && (z4 || !a(charSequence, iCharCount, i5, dVar.b()))) {
            bVar.b(charSequence, iCharCount, i5, dVar.b());
        }
        return bVar.a();
    }

    CharSequence c(CharSequence charSequence, int i5, int i6, int i7, boolean z4) {
        j[] jVarArr;
        int iMin = i5;
        int iMax = i6;
        int length = i7;
        q qVar = charSequence instanceof Spannable ? new q((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(iMin + (-1), iMax + 1, j.class) > iMax) ? null : new q(charSequence);
        if (qVar != null && (jVarArr = (j[]) qVar.getSpans(iMin, iMax, j.class)) != null && jVarArr.length > 0) {
            for (j jVar : jVarArr) {
                int spanStart = qVar.getSpanStart(jVar);
                int spanEnd = qVar.getSpanEnd(jVar);
                if (spanStart != iMax) {
                    qVar.removeSpan(jVar);
                }
                iMin = Math.min(spanStart, iMin);
                iMax = Math.max(spanEnd, iMax);
            }
        }
        int i8 = iMax;
        int i9 = iMin;
        if (i9 != i8 && i9 < charSequence.length()) {
            if (length != Integer.MAX_VALUE && qVar != null) {
                length -= ((j[]) qVar.getSpans(0, qVar.length(), j.class)).length;
            }
            q qVar2 = (q) d(charSequence, i9, i8, length, z4, new a(qVar, this.f1029a));
            if (qVar2 != null) {
                return qVar2.b();
            }
        }
        return charSequence;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static class c implements b {

        /* renamed from: a, reason: collision with root package name */
        private final String f1036a;

        c(String str) {
            this.f1036a = str;
        }

        @Override // androidx.emoji2.text.i.b
        public boolean b(CharSequence charSequence, int i5, int i6, o oVar) {
            if (!TextUtils.equals(charSequence.subSequence(i5, i6), this.f1036a)) {
                return true;
            }
            oVar.l(true);
            return false;
        }

        @Override // androidx.emoji2.text.i.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public c a() {
            return this;
        }
    }
}
