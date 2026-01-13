package b4;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class d implements a4.d {

    /* renamed from: a, reason: collision with root package name */
    private final CharSequence f1373a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1374b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1375c;

    /* renamed from: d, reason: collision with root package name */
    private final u3.p f1376d;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements Iterator, w3.a {

        /* renamed from: m, reason: collision with root package name */
        private int f1377m = -1;

        /* renamed from: n, reason: collision with root package name */
        private int f1378n;

        /* renamed from: o, reason: collision with root package name */
        private int f1379o;

        /* renamed from: p, reason: collision with root package name */
        private y3.f f1380p;

        /* renamed from: q, reason: collision with root package name */
        private int f1381q;

        a() {
            int iL = y3.g.l(d.this.f1374b, 0, d.this.f1373a.length());
            this.f1378n = iL;
            this.f1379o = iL;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void b() {
            /*
                r6 = this;
                int r0 = r6.f1379o
                r1 = 0
                if (r0 >= 0) goto Lb
                r6.f1377m = r1
                r0 = 0
                r6.f1380p = r0
                return
            Lb:
                b4.d r0 = b4.d.this
                int r0 = b4.d.c(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L22
                int r0 = r6.f1381q
                int r0 = r0 + r3
                r6.f1381q = r0
                b4.d r4 = b4.d.this
                int r4 = b4.d.c(r4)
                if (r0 >= r4) goto L30
            L22:
                int r0 = r6.f1379o
                b4.d r4 = b4.d.this
                java.lang.CharSequence r4 = b4.d.b(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L46
            L30:
                y3.f r0 = new y3.f
                int r1 = r6.f1378n
                b4.d r4 = b4.d.this
                java.lang.CharSequence r4 = b4.d.b(r4)
                int r4 = b4.o.A(r4)
                r0.<init>(r1, r4)
                r6.f1380p = r0
                r6.f1379o = r2
                goto L9b
            L46:
                b4.d r0 = b4.d.this
                u3.p r0 = b4.d.a(r0)
                b4.d r4 = b4.d.this
                java.lang.CharSequence r4 = b4.d.b(r4)
                int r5 = r6.f1379o
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.f(r4, r5)
                i3.n r0 = (i3.n) r0
                if (r0 != 0) goto L76
                y3.f r0 = new y3.f
                int r1 = r6.f1378n
                b4.d r4 = b4.d.this
                java.lang.CharSequence r4 = b4.d.b(r4)
                int r4 = b4.o.A(r4)
                r0.<init>(r1, r4)
                r6.f1380p = r0
                r6.f1379o = r2
                goto L9b
            L76:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f1378n
                y3.f r4 = y3.g.o(r4, r2)
                r6.f1380p = r4
                int r2 = r2 + r0
                r6.f1378n = r2
                if (r0 != 0) goto L98
                r1 = r3
            L98:
                int r2 = r2 + r1
                r6.f1379o = r2
            L9b:
                r6.f1377m = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: b4.d.a.b():void");
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public y3.f next() {
            if (this.f1377m == -1) {
                b();
            }
            if (this.f1377m == 0) {
                throw new NoSuchElementException();
            }
            y3.f fVar = this.f1380p;
            v3.n.c(fVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f1380p = null;
            this.f1377m = -1;
            return fVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f1377m == -1) {
                b();
            }
            return this.f1377m == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public d(CharSequence charSequence, int i5, int i6, u3.p pVar) {
        v3.n.e(charSequence, "input");
        v3.n.e(pVar, "getNextMatch");
        this.f1373a = charSequence;
        this.f1374b = i5;
        this.f1375c = i6;
        this.f1376d = pVar;
    }

    @Override // a4.d
    public Iterator iterator() {
        return new a();
    }
}
