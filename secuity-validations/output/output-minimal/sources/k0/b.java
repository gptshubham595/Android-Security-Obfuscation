package k0;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.r2;
import androidx.compose.ui.platform.s2;
import i.d0;
import i.m0;
import i3.x;
import j3.q;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import k0.b;
import k1.a0;
import k1.r;
import k1.t;
import k1.v;
import k1.w;
import n1.j2;
import n1.k2;
import u3.p;
import y1.u;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class b implements o, androidx.lifecycle.e, View.OnAttachStateChangeListener {
    public static final a B = new a(null);
    public static final int C = 8;

    /* renamed from: m, reason: collision with root package name */
    private final AndroidComposeView f3032m;

    /* renamed from: n, reason: collision with root package name */
    private u3.a f3033n;

    /* renamed from: o, reason: collision with root package name */
    private g1.d f3034o;

    /* renamed from: w, reason: collision with root package name */
    private long f3042w;

    /* renamed from: y, reason: collision with root package name */
    private r2 f3044y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f3045z;

    /* renamed from: p, reason: collision with root package name */
    private final List f3035p = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    private long f3036q = 100;

    /* renamed from: r, reason: collision with root package name */
    private EnumC0054b f3037r = EnumC0054b.f3046m;

    /* renamed from: s, reason: collision with root package name */
    private boolean f3038s = true;

    /* renamed from: t, reason: collision with root package name */
    private final e4.g f3039t = e4.j.b(1, null, null, 6, null);

    /* renamed from: u, reason: collision with root package name */
    private final Handler f3040u = new Handler(Looper.getMainLooper());

    /* renamed from: v, reason: collision with root package name */
    private i.m f3041v = i.n.b();

    /* renamed from: x, reason: collision with root package name */
    private d0 f3043x = i.n.c();
    private final Runnable A = new Runnable() { // from class: k0.a
        @Override // java.lang.Runnable
        public final void run() {
            b.l(this.f3031m);
        }
    };

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: k0.b$b, reason: collision with other inner class name */
    private static final class EnumC0054b {

        /* renamed from: m, reason: collision with root package name */
        public static final EnumC0054b f3046m = new EnumC0054b("SHOW_ORIGINAL", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final EnumC0054b f3047n = new EnumC0054b("SHOW_TRANSLATED", 1);

        /* renamed from: o, reason: collision with root package name */
        private static final /* synthetic */ EnumC0054b[] f3048o;

        /* renamed from: p, reason: collision with root package name */
        private static final /* synthetic */ p3.a f3049p;

        static {
            EnumC0054b[] enumC0054bArrA = a();
            f3048o = enumC0054bArrA;
            f3049p = p3.b.a(enumC0054bArrA);
        }

        private EnumC0054b(String str, int i5) {
        }

        private static final /* synthetic */ EnumC0054b[] a() {
            return new EnumC0054b[]{f3046m, f3047n};
        }

        public static EnumC0054b valueOf(String str) {
            return (EnumC0054b) Enum.valueOf(EnumC0054b.class, str);
        }

        public static EnumC0054b[] values() {
            return (EnumC0054b[]) f3048o.clone();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f3050a = new c();

        private c() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        private final void b(b bVar, LongSparseArray longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            t tVar;
            r rVarB;
            k1.a aVar;
            u3.l lVar;
            int size = longSparseArray.size();
            for (int i5 = 0; i5 < size; i5++) {
                long jKeyAt = longSparseArray.keyAt(i5);
                ViewTranslationResponse viewTranslationResponseA = i.a(longSparseArray.get(jKeyAt));
                if (viewTranslationResponseA != null && (value = viewTranslationResponseA.getValue("android:text")) != null && (text = value.getText()) != null && (tVar = (t) bVar.o().b((int) jKeyAt)) != null && (rVarB = tVar.b()) != null && (aVar = (k1.a) k1.l.a(rVarB.y(), k1.j.f3109a.y())) != null && (lVar = (u3.l) aVar.a()) != null) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(b bVar, LongSparseArray longSparseArray) {
            f3050a.b(bVar, longSparseArray);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void c(k0.b r15, long[] r16, int[] r17, java.util.function.Consumer r18) {
            /*
                r14 = this;
                r0 = r16
                int r1 = r0.length
                r2 = 0
            L4:
                if (r2 >= r1) goto L72
                r3 = r0[r2]
                i.m r5 = r15.o()
                int r3 = (int) r3
                java.lang.Object r3 = r5.b(r3)
                k1.t r3 = (k1.t) r3
                if (r3 == 0) goto L6d
                k1.r r3 = r3.b()
                if (r3 != 0) goto L1c
                goto L6d
            L1c:
                k0.d.a()
                androidx.compose.ui.platform.AndroidComposeView r4 = r15.p()
                android.view.autofill.AutofillId r4 = k0.e.a(r4)
                int r5 = r3.q()
                long r5 = (long) r5
                android.view.translation.ViewTranslationRequest$Builder r4 = k0.c.a(r4, r5)
                k1.k r3 = r3.y()
                k1.w r5 = k1.w.f3158a
                k1.a0 r5 = r5.G()
                java.lang.Object r3 = k1.l.a(r3, r5)
                r5 = r3
                java.util.List r5 = (java.util.List) r5
                if (r5 == 0) goto L6d
                r12 = 62
                r13 = 0
                java.lang.String r6 = "\n"
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                java.lang.String r3 = a2.a.d(r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r3 == 0) goto L6d
                n1.d r5 = new n1.d
                r6 = 0
                r7 = 2
                r5.<init>(r3, r6, r7, r6)
                java.lang.String r3 = "android:text"
                android.view.translation.TranslationRequestValue r5 = k0.f.a(r5)
                k0.g.a(r4, r3, r5)
                android.view.translation.ViewTranslationRequest r3 = k0.h.a(r4)
                r4 = r18
                r4.accept(r3)
                goto L6f
            L6d:
                r4 = r18
            L6f:
                int r2 = r2 + 1
                goto L4
            L72:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: k0.b.c.c(k0.b, long[], int[], java.util.function.Consumer):void");
        }

        public final void d(final b bVar, final LongSparseArray longSparseArray) {
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            if (v3.n.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                b(bVar, longSparseArray);
            } else {
                bVar.p().post(new Runnable() { // from class: k0.l
                    @Override // java.lang.Runnable
                    public final void run() {
                        b.c.e(bVar, longSparseArray);
                    }
                });
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f3051a;

        static {
            int[] iArr = new int[n.values().length];
            try {
                iArr[n.f3065m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n.f3066n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3051a = iArr;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class e extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        Object f3052p;

        /* renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f3053q;

        /* renamed from: s, reason: collision with root package name */
        int f3055s;

        e(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f3053q = obj;
            this.f3055s |= Integer.MIN_VALUE;
            return b.this.d(this);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class f extends v3.o implements p {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ r2 f3056n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ b f3057o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(r2 r2Var, b bVar) {
            super(2);
            this.f3056n = r2Var;
            this.f3057o = bVar;
        }

        public final void c(int i5, r rVar) {
            if (this.f3056n.a().a(rVar.q())) {
                return;
            }
            this.f3057o.J(i5, rVar);
            this.f3057o.v();
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c(((Number) obj).intValue(), (r) obj2);
            return x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class g extends v3.o implements p {
        g() {
            super(2);
        }

        public final void c(int i5, r rVar) {
            b.this.J(i5, rVar);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c(((Number) obj).intValue(), (r) obj2);
            return x.f2830a;
        }
    }

    public b(AndroidComposeView androidComposeView, u3.a aVar) {
        this.f3032m = androidComposeView;
        this.f3033n = aVar;
        this.f3044y = new r2(androidComposeView.getSemanticsOwner().d(), i.n.b());
    }

    private final void D(r rVar, r2 r2Var) {
        m(rVar, new f(r2Var, this));
        List listV = rVar.v();
        int size = listV.size();
        for (int i5 = 0; i5 < size; i5++) {
            r rVar2 = (r) listV.get(i5);
            if (o().a(rVar2.q()) && this.f3043x.a(rVar2.q())) {
                Object objB = this.f3043x.b(rVar2.q());
                if (objB == null) {
                    a1.a.c("node not present in pruned tree before this change");
                    throw new i3.f();
                }
                D(rVar2, (r2) objB);
            }
        }
    }

    private final void E() {
        d0 d0Var = this.f3043x;
        int[] iArr = d0Var.f2595b;
        long[] jArr = d0Var.f2594a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        int i8 = iArr[(i5 << 3) + i7];
                        if (!o().a(i8)) {
                            h(i8);
                            v();
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    private final void F(int i5, String str) {
        g1.d dVar;
        if (Build.VERSION.SDK_INT >= 29 && (dVar = this.f3034o) != null) {
            AutofillId autofillIdB = dVar.b(i5);
            if (autofillIdB != null) {
                dVar.f(autofillIdB, str);
            } else {
                a1.a.c("Invalid content capture ID");
                throw new i3.f();
            }
        }
    }

    private final void G() {
        k1.a aVar;
        u3.l lVar;
        i.m mVarO = o();
        Object[] objArr = mVarO.f2596c;
        long[] jArr = mVarO.f2594a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        k1.k kVarY = ((t) objArr[(i5 << 3) + i7]).b().y();
                        if (v3.n.a(k1.l.a(kVarY, w.f3158a.s()), Boolean.FALSE) && (aVar = (k1.a) k1.l.a(kVarY, k1.j.f3109a.z())) != null && (lVar = (u3.l) aVar.a()) != null) {
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    private final g1.f I(r rVar, int i5) {
        g1.b bVarA;
        AutofillId autofillIdA;
        String strE;
        g1.d dVar = this.f3034o;
        if (dVar == null || Build.VERSION.SDK_INT < 29 || (bVarA = g1.e.a(this.f3032m)) == null) {
            return null;
        }
        if (rVar.t() != null) {
            autofillIdA = dVar.b(r4.q());
            if (autofillIdA == null) {
                return null;
            }
        } else {
            autofillIdA = bVarA.a();
        }
        g1.f fVarC = dVar.c(autofillIdA, rVar.q());
        if (fVarC == null) {
            return null;
        }
        k1.k kVarY = rVar.y();
        w wVar = w.f3158a;
        if (kVarY.d(wVar.y())) {
            return null;
        }
        Bundle bundleA = fVarC.a();
        if (bundleA != null) {
            bundleA.putLong("android.view.contentcapture.EventTimestamp", this.f3042w);
            bundleA.putInt("android.view.ViewStructure.extra.EXTRA_VIEW_NODE_INDEX", i5);
        }
        String str = (String) k1.l.a(kVarY, wVar.F());
        if (str != null) {
            fVarC.e(rVar.q(), null, null, str);
        }
        if (((Boolean) k1.l.a(kVarY, wVar.t())) != null) {
            fVarC.b("android.widget.ViewGroup");
        }
        List list = (List) k1.l.a(kVarY, wVar.G());
        if (list != null) {
            fVarC.b("android.widget.TextView");
            fVarC.f(a2.a.d(list, "\n", null, null, 0, null, null, 62, null));
        }
        n1.d dVar2 = (n1.d) k1.l.a(kVarY, wVar.g());
        if (dVar2 != null) {
            fVarC.b("android.widget.EditText");
            fVarC.f(dVar2);
        }
        List list2 = (List) k1.l.a(kVarY, wVar.d());
        if (list2 != null) {
            fVarC.c(a2.a.d(list2, "\n", null, null, 0, null, null, 62, null));
        }
        k1.f fVar = (k1.f) k1.l.a(kVarY, wVar.A());
        if (fVar != null && (strE = s2.e(fVar.p())) != null) {
            fVarC.b(strE);
        }
        k2 k2VarC = s2.c(kVarY);
        if (k2VarC != null) {
            j2 j2VarK = k2VarC.k();
            fVarC.g(u.h(j2VarK.i().l()) * j2VarK.b().getDensity() * j2VarK.b().J(), 0, 0, 0);
        }
        o0.g gVarJ = rVar.j();
        fVarC.d((int) gVarJ.e(), (int) gVarJ.h(), 0, 0, (int) (gVarJ.f() - gVarJ.e()), (int) (gVarJ.c() - gVarJ.h()));
        return fVarC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(int i5, r rVar) {
        if (s()) {
            M(rVar);
            e(rVar.q(), I(rVar, i5));
            m(rVar, new g());
        }
    }

    private final void K(r rVar) {
        if (s()) {
            h(rVar.q());
            List listV = rVar.v();
            int size = listV.size();
            for (int i5 = 0; i5 < size; i5++) {
                K((r) listV.get(i5));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void L() {
        /*
            r16 = this;
            r0 = r16
            i.d0 r1 = r0.f3043x
            r1.g()
            i.m r1 = r0.o()
            int[] r2 = r1.f2595b
            java.lang.Object[] r3 = r1.f2596c
            long[] r1 = r1.f2594a
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L62
            r6 = 0
        L17:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L5d
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L31:
            if (r11 >= r9) goto L5b
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L57
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            k1.t r12 = (k1.t) r12
            i.d0 r14 = r0.f3043x
            androidx.compose.ui.platform.r2 r15 = new androidx.compose.ui.platform.r2
            k1.r r12 = r12.b()
            i.m r5 = r0.o()
            r15.<init>(r12, r5)
            r14.q(r13, r15)
        L57:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L31
        L5b:
            if (r9 != r10) goto L62
        L5d:
            if (r6 == r4) goto L62
            int r6 = r6 + 1
            goto L17
        L62:
            androidx.compose.ui.platform.r2 r1 = new androidx.compose.ui.platform.r2
            androidx.compose.ui.platform.AndroidComposeView r2 = r0.f3032m
            k1.u r2 = r2.getSemanticsOwner()
            k1.r r2 = r2.d()
            i.m r3 = r0.o()
            r1.<init>(r2, r3)
            r0.f3044y = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.b.L():void");
    }

    private final void M(r rVar) {
        k1.a aVar;
        u3.l lVar;
        u3.l lVar2;
        k1.k kVarY = rVar.y();
        Boolean bool = (Boolean) k1.l.a(kVarY, w.f3158a.s());
        if (this.f3037r == EnumC0054b.f3046m && v3.n.a(bool, Boolean.TRUE)) {
            k1.a aVar2 = (k1.a) k1.l.a(kVarY, k1.j.f3109a.z());
            if (aVar2 == null || (lVar2 = (u3.l) aVar2.a()) == null) {
                return;
            }
            return;
        }
        if (this.f3037r != EnumC0054b.f3047n || !v3.n.a(bool, Boolean.FALSE) || (aVar = (k1.a) k1.l.a(kVarY, k1.j.f3109a.z())) == null || (lVar = (u3.l) aVar.a()) == null) {
            return;
        }
    }

    private final void e(int i5, g1.f fVar) {
        if (fVar == null) {
            return;
        }
        this.f3035p.add(new m(i5, this.f3042w, n.f3065m, fVar));
    }

    private final void h(int i5) {
        this.f3035p.add(new m(i5, this.f3042w, n.f3066n, null));
    }

    private final void j(i.m mVar) {
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        long[] jArr2;
        long j5;
        char c5;
        long j6;
        int i5;
        r rVar;
        int i6;
        r rVar2;
        long j7;
        int i7;
        long[] jArr3;
        i.m mVar2 = mVar;
        int[] iArr3 = mVar2.f2595b;
        long[] jArr4 = mVar2.f2594a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i8 = 0;
        while (true) {
            long j8 = jArr4[i8];
            char c6 = 7;
            long j9 = -9187201950435737472L;
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8;
                int i10 = 8 - ((~(i8 - length)) >>> 31);
                int i11 = 0;
                while (i11 < i10) {
                    if ((j8 & 255) < 128) {
                        int i12 = iArr3[(i8 << 3) + i11];
                        c5 = c6;
                        r2 r2Var = (r2) this.f3043x.b(i12);
                        t tVar = (t) mVar2.b(i12);
                        r rVarB = tVar != null ? tVar.b() : null;
                        if (rVarB == null) {
                            a1.a.c("no value for specified key");
                            throw new i3.f();
                        }
                        if (r2Var == null) {
                            m0 m0VarN = rVarB.y().n();
                            j6 = j9;
                            Object[] objArr = m0VarN.f2675b;
                            long[] jArr5 = m0VarN.f2674a;
                            int length2 = jArr5.length - 2;
                            if (length2 >= 0) {
                                int i13 = 0;
                                int i14 = i9;
                                while (true) {
                                    long j10 = jArr5[i13];
                                    iArr2 = iArr3;
                                    if ((((~j10) << c5) & j10 & j6) != j6) {
                                        int i15 = 8 - ((~(i13 - length2)) >>> 31);
                                        int i16 = 0;
                                        while (i16 < i15) {
                                            if ((j10 & 255) < 128) {
                                                i7 = i16;
                                                a0 a0Var = (a0) objArr[(i13 << 3) + i16];
                                                w wVar = w.f3158a;
                                                jArr3 = jArr4;
                                                if (v3.n.a(a0Var, wVar.G())) {
                                                    List list = (List) k1.l.a(rVarB.y(), wVar.G());
                                                    F(rVarB.q(), String.valueOf(list != null ? (n1.d) q.H(list) : null));
                                                }
                                            } else {
                                                i7 = i16;
                                                jArr3 = jArr4;
                                            }
                                            j10 >>= i14;
                                            i16 = i7 + 1;
                                            jArr4 = jArr3;
                                        }
                                        jArr2 = jArr4;
                                        if (i15 != i14) {
                                            break;
                                        }
                                    } else {
                                        jArr2 = jArr4;
                                    }
                                    if (i13 == length2) {
                                        break;
                                    }
                                    i13++;
                                    iArr3 = iArr2;
                                    jArr4 = jArr2;
                                    i14 = 8;
                                }
                            } else {
                                iArr2 = iArr3;
                                jArr2 = jArr4;
                            }
                        } else {
                            iArr2 = iArr3;
                            jArr2 = jArr4;
                            j6 = j9;
                            m0 m0VarN2 = rVarB.y().n();
                            Object[] objArr2 = m0VarN2.f2675b;
                            long[] jArr6 = m0VarN2.f2674a;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i17 = 0;
                                while (true) {
                                    long j11 = jArr6[i17];
                                    long[] jArr7 = jArr6;
                                    Object[] objArr3 = objArr2;
                                    if ((((~j11) << c5) & j11 & j6) != j6) {
                                        int i18 = 8 - ((~(i17 - length3)) >>> 31);
                                        int i19 = 0;
                                        while (i19 < i18) {
                                            if ((j11 & 255) < 128) {
                                                i6 = i19;
                                                a0 a0Var2 = (a0) objArr3[(i17 << 3) + i19];
                                                w wVar2 = w.f3158a;
                                                rVar2 = rVarB;
                                                if (v3.n.a(a0Var2, wVar2.G())) {
                                                    List list2 = (List) k1.l.a(r2Var.b(), wVar2.G());
                                                    n1.d dVar = list2 != null ? (n1.d) q.H(list2) : null;
                                                    j7 = j8;
                                                    List list3 = (List) k1.l.a(rVar2.y(), wVar2.G());
                                                    n1.d dVar2 = list3 != null ? (n1.d) q.H(list3) : null;
                                                    if (!v3.n.a(dVar, dVar2)) {
                                                        F(rVar2.q(), String.valueOf(dVar2));
                                                    }
                                                }
                                                j11 >>= 8;
                                                i19 = i6 + 1;
                                                rVarB = rVar2;
                                                j8 = j7;
                                            } else {
                                                i6 = i19;
                                                rVar2 = rVarB;
                                            }
                                            j7 = j8;
                                            j11 >>= 8;
                                            i19 = i6 + 1;
                                            rVarB = rVar2;
                                            j8 = j7;
                                        }
                                        rVar = rVarB;
                                        j5 = j8;
                                        if (i18 != 8) {
                                            break;
                                        }
                                    } else {
                                        rVar = rVarB;
                                        j5 = j8;
                                    }
                                    if (i17 == length3) {
                                        break;
                                    }
                                    i17++;
                                    objArr2 = objArr3;
                                    jArr6 = jArr7;
                                    rVarB = rVar;
                                    j8 = j5;
                                }
                            }
                            i5 = 8;
                        }
                        j5 = j8;
                        i5 = 8;
                    } else {
                        iArr2 = iArr3;
                        jArr2 = jArr4;
                        j5 = j8;
                        c5 = c6;
                        j6 = j9;
                        i5 = i9;
                    }
                    j8 = j5 >> i5;
                    i11++;
                    mVar2 = mVar;
                    i9 = i5;
                    c6 = c5;
                    j9 = j6;
                    iArr3 = iArr2;
                    jArr4 = jArr2;
                }
                iArr = iArr3;
                jArr = jArr4;
                if (i10 != i9) {
                    return;
                }
            } else {
                iArr = iArr3;
                jArr = jArr4;
            }
            if (i8 == length) {
                return;
            }
            i8++;
            mVar2 = mVar;
            iArr3 = iArr;
            jArr4 = jArr;
        }
    }

    private final void k() {
        k1.a aVar;
        u3.a aVar2;
        i.m mVarO = o();
        Object[] objArr = mVarO.f2596c;
        long[] jArr = mVarO.f2594a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        k1.k kVarY = ((t) objArr[(i5 << 3) + i7]).b().y();
                        if (k1.l.a(kVarY, w.f3158a.s()) != null && (aVar = (k1.a) k1.l.a(kVarY, k1.j.f3109a.a())) != null && (aVar2 = (u3.a) aVar.a()) != null) {
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0045, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(k0.b r4) {
        /*
            boolean r0 = r4.s()
            if (r0 != 0) goto L7
            return
        L7:
            java.lang.String r0 = "ContentCapture:changeChecker"
            android.os.Trace.beginSection(r0)
            androidx.compose.ui.platform.AndroidComposeView r0 = r4.f3032m     // Catch: java.lang.Throwable -> L45
            r1 = 1
            r2 = 0
            r3 = 0
            d1.k1.J(r0, r3, r1, r2)     // Catch: java.lang.Throwable -> L45
            r4.E()     // Catch: java.lang.Throwable -> L45
            java.lang.String r0 = "ContentCapture:sendAppearEvents"
            android.os.Trace.beginSection(r0)     // Catch: java.lang.Throwable -> L45
            androidx.compose.ui.platform.AndroidComposeView r0 = r4.f3032m     // Catch: java.lang.Throwable -> L40
            k1.u r0 = r0.getSemanticsOwner()     // Catch: java.lang.Throwable -> L40
            k1.r r0 = r0.d()     // Catch: java.lang.Throwable -> L40
            androidx.compose.ui.platform.r2 r1 = r4.f3044y     // Catch: java.lang.Throwable -> L40
            r4.D(r0, r1)     // Catch: java.lang.Throwable -> L40
            i3.x r0 = i3.x.f2830a     // Catch: java.lang.Throwable -> L40
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L45
            i.m r0 = r4.o()     // Catch: java.lang.Throwable -> L45
            r4.j(r0)     // Catch: java.lang.Throwable -> L45
            r4.L()     // Catch: java.lang.Throwable -> L45
            r4.f3045z = r3     // Catch: java.lang.Throwable -> L45
            android.os.Trace.endSection()
            return
        L40:
            r4 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L45
            throw r4     // Catch: java.lang.Throwable -> L45
        L45:
            r4 = move-exception
            android.os.Trace.endSection()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.b.l(k0.b):void");
    }

    private final void m(r rVar, p pVar) {
        List listV = rVar.v();
        int size = listV.size();
        int i5 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = listV.get(i6);
            if (o().a(((r) obj).q())) {
                pVar.f(Integer.valueOf(i5), obj);
                i5++;
            }
        }
    }

    private final void r() {
        k1.a aVar;
        u3.l lVar;
        i.m mVarO = o();
        Object[] objArr = mVarO.f2596c;
        long[] jArr = mVarO.f2594a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8 - ((~(i5 - length)) >>> 31);
                for (int i7 = 0; i7 < i6; i7++) {
                    if ((255 & j5) < 128) {
                        k1.k kVarY = ((t) objArr[(i5 << 3) + i7]).b().y();
                        if (v3.n.a(k1.l.a(kVarY, w.f3158a.s()), Boolean.TRUE) && (aVar = (k1.a) k1.l.a(kVarY, k1.j.f3109a.z())) != null && (lVar = (u3.l) aVar.a()) != null) {
                        }
                    }
                    j5 >>= 8;
                }
                if (i6 != 8) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    private final void t() {
        g1.d dVar = this.f3034o;
        if (dVar == null || Build.VERSION.SDK_INT < 29 || this.f3035p.isEmpty()) {
            return;
        }
        List list = this.f3035p;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            m mVar = (m) list.get(i5);
            int i6 = d.f3051a[mVar.c().ordinal()];
            if (i6 == 1) {
                g1.f fVarB = mVar.b();
                if (fVarB != null) {
                    dVar.d(fVarB.h());
                }
            } else {
                if (i6 != 2) {
                    throw new i3.l();
                }
                AutofillId autofillIdB = dVar.b(mVar.a());
                if (autofillIdB != null) {
                    dVar.e(autofillIdB);
                }
            }
        }
        dVar.a();
        this.f3035p.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v() {
        this.f3039t.u(x.f2830a);
    }

    public final void A() {
        this.f3038s = true;
        if (!s() || this.f3045z) {
            return;
        }
        this.f3045z = true;
        this.f3040u.post(this.A);
    }

    public final void B() {
        this.f3037r = EnumC0054b.f3047n;
        G();
    }

    public final void C(b bVar, LongSparseArray longSparseArray) {
        c.f3050a.d(bVar, longSparseArray);
    }

    @Override // androidx.lifecycle.e
    public void H(androidx.lifecycle.o oVar) {
        K(this.f3032m.getSemanticsOwner().d());
        t();
        this.f3034o = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0083, code lost:
    
        if (c4.o0.a(r5, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0083 -> B:13:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(m3.d r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof k0.b.e
            if (r0 == 0) goto L13
            r0 = r9
            k0.b$e r0 = (k0.b.e) r0
            int r1 = r0.f3055s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f3055s = r1
            goto L18
        L13:
            k0.b$e r0 = new k0.b$e
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f3053q
            java.lang.Object r1 = n3.b.e()
            int r2 = r0.f3055s
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r2 = r0.f3052p
            e4.i r2 = (e4.i) r2
            i3.q.b(r9)
        L2f:
            r9 = r2
            goto L4a
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L39:
            java.lang.Object r2 = r0.f3052p
            e4.i r2 = (e4.i) r2
            i3.q.b(r9)
            goto L58
        L41:
            i3.q.b(r9)
            e4.g r9 = r8.f3039t
            e4.i r9 = r9.iterator()
        L4a:
            r0.f3052p = r9
            r0.f3055s = r4
            java.lang.Object r2 = r9.a(r0)
            if (r2 != r1) goto L55
            goto L85
        L55:
            r7 = r2
            r2 = r9
            r9 = r7
        L58:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L86
            r2.next()
            boolean r9 = r8.s()
            if (r9 == 0) goto L6c
            r8.t()
        L6c:
            boolean r9 = r8.f3045z
            if (r9 != 0) goto L79
            r8.f3045z = r4
            android.os.Handler r9 = r8.f3040u
            java.lang.Runnable r5 = r8.A
            r9.post(r5)
        L79:
            long r5 = r8.f3036q
            r0.f3052p = r2
            r0.f3055s = r3
            java.lang.Object r9 = c4.o0.a(r5, r0)
            if (r9 != r1) goto L2f
        L85:
            return r1
        L86:
            i3.x r9 = i3.x.f2830a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: k0.b.d(m3.d):java.lang.Object");
    }

    public final i.m o() {
        if (this.f3038s) {
            this.f3038s = false;
            this.f3041v = v.a(this.f3032m.getSemanticsOwner(), -1);
            this.f3042w = System.currentTimeMillis();
        }
        return this.f3041v;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f3040u.removeCallbacks(this.A);
        this.f3034o = null;
    }

    public final AndroidComposeView p() {
        return this.f3032m;
    }

    public final boolean s() {
        return o.f3069h.a() && this.f3034o != null;
    }

    @Override // androidx.lifecycle.e
    public void u(androidx.lifecycle.o oVar) {
        this.f3034o = (g1.d) this.f3033n.a();
        J(-1, this.f3032m.getSemanticsOwner().d());
        t();
    }

    public final void w() {
        this.f3037r = EnumC0054b.f3046m;
        k();
    }

    public final void x(long[] jArr, int[] iArr, Consumer consumer) {
        c.f3050a.c(this, jArr, iArr, consumer);
    }

    public final void y() {
        this.f3037r = EnumC0054b.f3046m;
        r();
    }

    public final void z() {
        this.f3038s = true;
        if (s()) {
            v();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }
}
