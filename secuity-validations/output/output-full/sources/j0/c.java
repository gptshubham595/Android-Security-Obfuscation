package j0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.lifecycle.e0;
import androidx.lifecycle.f;
import androidx.lifecycle.u;
import androidx.lifecycle.z;
import b1.i1;
import c1.c2;
import c1.i0;
import c1.r;
import c1.w;
import i.l;
import i.m;
import i.v;
import i1.p;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p3.g;
import y3.j;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c implements f, View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final w f1771d;

    /* renamed from: e, reason: collision with root package name */
    public final r f1772e;

    /* renamed from: f, reason: collision with root package name */
    public e1.b f1773f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f1774g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final long f1775h = 100;

    /* renamed from: i, reason: collision with root package name */
    public a f1776i = a.f1764d;

    /* renamed from: j, reason: collision with root package name */
    public boolean f1777j = true;

    /* renamed from: k, reason: collision with root package name */
    public final y3.c f1778k = j.a(1, null, 6);

    /* renamed from: l, reason: collision with root package name */
    public final Handler f1779l = new Handler(Looper.getMainLooper());

    /* renamed from: m, reason: collision with root package name */
    public v f1780m;

    /* renamed from: n, reason: collision with root package name */
    public long f1781n;

    /* renamed from: o, reason: collision with root package name */
    public final v f1782o;

    /* renamed from: p, reason: collision with root package name */
    public c2 f1783p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1784q;

    /* renamed from: r, reason: collision with root package name */
    public final z f1785r;

    public c(w wVar, r rVar) {
        this.f1771d = wVar;
        this.f1772e = rVar;
        v vVar = m.f1551a;
        g.c(vVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f1780m = vVar;
        this.f1782o = new v();
        i1.m mVarA = wVar.getSemanticsOwner().a();
        g.c(vVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f1783p = new c2(mVarA, vVar);
        this.f1785r = new z(6, this);
    }

    @Override // androidx.lifecycle.f
    public final void c(u uVar) {
        m(this.f1771d.getSemanticsOwner().a());
        i();
        this.f1773f = null;
    }

    @Override // androidx.lifecycle.f
    public final void d(u uVar) {
        this.f1773f = (e1.b) this.f1772e.a();
        l(-1, this.f1771d.getSemanticsOwner().a());
        i();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007d -> B:17:0x0047). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(j3.c r8) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r8 instanceof j0.b
            if (r0 == 0) goto L13
            r0 = r8
            j0.b r0 = (j0.b) r0
            int r1 = r0.f1770j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1770j = r1
            goto L18
        L13:
            j0.b r0 = new j0.b
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f1768h
            int r1 = r0.f1770j
            r2 = 2
            r3 = 1
            i3.a r4 = i3.a.f1753d
            if (r1 == 0) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2c
            y3.b r1 = r0.f1767g
            r3.a.M(r8)
            goto L47
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L34:
            y3.b r1 = r0.f1767g
            r3.a.M(r8)
            goto L52
        L3a:
            r3.a.M(r8)
            y3.c r8 = r7.f1778k
            r8.getClass()
            y3.b r1 = new y3.b
            r1.<init>(r8)
        L47:
            r0.f1767g = r1
            r0.f1770j = r3
            java.lang.Object r8 = r1.b(r0)
            if (r8 != r4) goto L52
            goto L7f
        L52:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L80
            r1.c()
            boolean r8 = r7.h()
            if (r8 == 0) goto L66
            r7.i()
        L66:
            boolean r8 = r7.f1784q
            if (r8 != 0) goto L73
            r7.f1784q = r3
            android.os.Handler r8 = r7.f1779l
            androidx.lifecycle.z r5 = r7.f1785r
            r8.post(r5)
        L73:
            r0.f1767g = r1
            r0.f1770j = r2
            long r5 = r7.f1775h
            java.lang.Object r8 = w3.u.b(r5, r0)
            if (r8 != r4) goto L47
        L7f:
            return r4
        L80:
            d3.n r8 = d3.n.f1059a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.c.e(j3.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(i.l r35) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.c.f(i.l):void");
    }

    public final l g() {
        if (this.f1777j) {
            this.f1777j = false;
            this.f1780m = p.b(this.f1771d.getSemanticsOwner());
            this.f1781n = System.currentTimeMillis();
        }
        return this.f1780m;
    }

    public final boolean h() {
        return this.f1773f != null;
    }

    public final void i() {
        e1.b bVar = this.f1773f;
        if (bVar == null) {
            return;
        }
        Object obj = bVar.f1114b;
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        ArrayList arrayList = this.f1774g;
        if (arrayList.isEmpty()) {
            return;
        }
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            d dVar = (d) arrayList.get(i4);
            int iOrdinal = dVar.f1788c.ordinal();
            if (iOrdinal == 0) {
                a1.d dVar2 = dVar.f1789d;
                if (dVar2 != null) {
                    ViewStructure viewStructure = (ViewStructure) dVar2.f37e;
                    if (Build.VERSION.SDK_INT >= 29) {
                        c2.a.d(e0.g(obj), viewStructure);
                    }
                }
            } else {
                if (iOrdinal != 1) {
                    throw new d3.d();
                }
                AutofillId autofillIdA = bVar.a(dVar.f1786a);
                if (autofillIdA != null && Build.VERSION.SDK_INT >= 29) {
                    c2.a.e(e0.g(obj), autofillIdA);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            ContentCaptureSession contentCaptureSessionG = e0.g(obj);
            e1.a aVarQ = a.a.q(bVar.f1113a);
            Objects.requireNonNull(aVarQ);
            c2.a.g(contentCaptureSessionG, i0.c(aVarQ.f1112a), new long[]{Long.MIN_VALUE});
        }
        arrayList.clear();
    }

    public final void j(i1.m mVar, c2 c2Var) {
        i1 i1Var = new i1(2, c2Var, this);
        mVar.getClass();
        List listI = mVar.i((4 & 1) != 0 ? !mVar.f1672b : false, (4 & 2) == 0);
        int size = listI.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = listI.get(i5);
            if (g().a(((i1.m) obj).f1677g)) {
                i1Var.g(Integer.valueOf(i4), obj);
                i4++;
            }
        }
        List listI2 = mVar.i((4 & 1) != 0 ? !mVar.f1672b : false, (4 & 2) == 0);
        int size2 = listI2.size();
        for (int i6 = 0; i6 < size2; i6++) {
            i1.m mVar2 = (i1.m) listI2.get(i6);
            l lVarG = g();
            int i7 = mVar2.f1677g;
            if (lVarG.a(i7)) {
                v vVar = this.f1782o;
                if (vVar.a(i7)) {
                    Object objB = vVar.b(i7);
                    if (objB == null) {
                        throw b1.c.d("node not present in pruned tree before this change");
                    }
                    j(mVar2, (c2) objB);
                } else {
                    continue;
                }
            }
        }
    }

    public final void k(String str, int i4) {
        e1.b bVar;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29 && (bVar = this.f1773f) != null) {
            AutofillId autofillIdA = bVar.a(i4);
            if (autofillIdA == null) {
                throw b1.c.d("Invalid content capture ID");
            }
            if (i5 >= 29) {
                c2.a.f(e0.g(bVar.f1114b), autofillIdA, str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(int r19, i1.m r20) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.c.l(int, i1.m):void");
    }

    public final void m(i1.m mVar) {
        if (h()) {
            this.f1774g.add(new d(mVar.f1677g, this.f1781n, e.f1791e, null));
            List listI = mVar.i((4 & 1) != 0 ? !mVar.f1672b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i4 = 0; i4 < size; i4++) {
                m((i1.m) listI.get(i4));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void n() {
        /*
            r17 = this;
            r0 = r17
            i.v r1 = r0.f1782o
            r1.c()
            i.l r2 = r0.g()
            int[] r3 = r2.f1546b
            java.lang.Object[] r4 = r2.f1547c
            long[] r2 = r2.f1545a
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L5e
            r7 = 0
        L17:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L59
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = 0
        L31:
            if (r12 >= r10) goto L57
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L53
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            i1.n r13 = (i1.n) r13
            c1.c2 r15 = new c1.c2
            i1.m r13 = r13.f1678a
            i.l r6 = r0.g()
            r15.<init>(r13, r6)
            r1.g(r14, r15)
        L53:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L31
        L57:
            if (r10 != r11) goto L5e
        L59:
            if (r7 == r5) goto L5e
            int r7 = r7 + 1
            goto L17
        L5e:
            c1.c2 r1 = new c1.c2
            c1.w r2 = r0.f1771d
            i1.o r2 = r2.getSemanticsOwner()
            i1.m r2 = r2.a()
            i.l r3 = r0.g()
            r1.<init>(r2, r3)
            r0.f1783p = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: j0.c.n():void");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f1779l.removeCallbacks(this.f1785r);
        this.f1773f = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
