package c1;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import c1.e1;
import com.example.sample.R;
import h0.l;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class w extends ViewGroup implements b1.r1, b1.x1, androidx.lifecycle.f, b1.p1 {
    public static Class I0;
    public static Method J0;
    public static Method K0;
    public static final i.b0 L0 = new i.b0();
    public static o M0;
    public final ArrayList A;
    public final androidx.lifecycle.z A0;
    public ArrayList B;
    public boolean B0;
    public boolean C;
    public final t C0;
    public final v0.c D;
    public final f1 D0;
    public final n0.e E;
    public boolean E0;
    public o3.c F;
    public final y1 F0;
    public final i0.a G;
    public View G0;
    public final i0.c H;
    public final n2 H0;
    public boolean I;
    public final j J;
    public final i K;
    public final b1.t1 L;
    public boolean M;
    public b1 N;
    public w1.a O;
    public boolean P;
    public final b1.y0 Q;
    public long R;
    public final int[] S;
    public final float[] T;
    public final float[] U;
    public long V;
    public boolean W;

    /* renamed from: a0, reason: collision with root package name */
    public long f868a0;

    /* renamed from: b0, reason: collision with root package name */
    public final v.h1 f869b0;

    /* renamed from: c0, reason: collision with root package name */
    public final v.e0 f870c0;

    /* renamed from: d, reason: collision with root package name */
    public long f871d;

    /* renamed from: d0, reason: collision with root package name */
    public o3.c f872d0;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f873e;

    /* renamed from: e0, reason: collision with root package name */
    public final l f874e0;

    /* renamed from: f, reason: collision with root package name */
    public final b1.m0 f875f;

    /* renamed from: f0, reason: collision with root package name */
    public final m f876f0;

    /* renamed from: g, reason: collision with root package name */
    public final v.h1 f877g;

    /* renamed from: g0, reason: collision with root package name */
    public final n f878g0;

    /* renamed from: h, reason: collision with root package name */
    public final View f879h;

    /* renamed from: h0, reason: collision with root package name */
    public final e1.b f880h0;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f881i;

    /* renamed from: i0, reason: collision with root package name */
    public final p1.c f882i0;

    /* renamed from: j, reason: collision with root package name */
    public final l0.h f883j;

    /* renamed from: j0, reason: collision with root package name */
    public final AtomicReference f884j0;

    /* renamed from: k, reason: collision with root package name */
    public h3.i f885k;

    /* renamed from: k0, reason: collision with root package name */
    public final n2 f886k0;

    /* renamed from: l, reason: collision with root package name */
    public final k0.a f887l;

    /* renamed from: l0, reason: collision with root package name */
    public final n2 f888l0;

    /* renamed from: m, reason: collision with root package name */
    public final y1 f889m;

    /* renamed from: m0, reason: collision with root package name */
    public final v.h1 f890m0;

    /* renamed from: n, reason: collision with root package name */
    public final n0.k f891n;

    /* renamed from: n0, reason: collision with root package name */
    public int f892n0;

    /* renamed from: o, reason: collision with root package name */
    public final a1 f893o;

    /* renamed from: o0, reason: collision with root package name */
    public final v.h1 f894o0;

    /* renamed from: p, reason: collision with root package name */
    public final z0.l f895p;

    /* renamed from: p0, reason: collision with root package name */
    public final s0.b f896p0;

    /* renamed from: q, reason: collision with root package name */
    public final b1.k0 f897q;

    /* renamed from: q0, reason: collision with root package name */
    public final y1 f898q0;

    /* renamed from: r, reason: collision with root package name */
    public final i.v f899r;

    /* renamed from: r0, reason: collision with root package name */
    public final a1.b f900r0;

    /* renamed from: s, reason: collision with root package name */
    public final j1.a f901s;

    /* renamed from: s0, reason: collision with root package name */
    public final n2 f902s0;

    /* renamed from: t, reason: collision with root package name */
    public final w f903t;

    /* renamed from: t0, reason: collision with root package name */
    public MotionEvent f904t0;

    /* renamed from: u, reason: collision with root package name */
    public final i1.o f905u;

    /* renamed from: u0, reason: collision with root package name */
    public long f906u0;

    /* renamed from: v, reason: collision with root package name */
    public final d0 f907v;

    /* renamed from: v0, reason: collision with root package name */
    public final b1.d1 f908v0;

    /* renamed from: w, reason: collision with root package name */
    public j0.c f909w;
    public final i.b0 w0;

    /* renamed from: x, reason: collision with root package name */
    public final h f910x;

    /* renamed from: x0, reason: collision with root package name */
    public float f911x0;

    /* renamed from: y, reason: collision with root package name */
    public final n0.e f912y;

    /* renamed from: y0, reason: collision with root package name */
    public float f913y0;

    /* renamed from: z, reason: collision with root package name */
    public final i0.j f914z;

    /* renamed from: z0, reason: collision with root package name */
    public final u f915z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v34, types: [c1.l] */
    /* JADX WARN: Type inference failed for: r1v35, types: [c1.m] */
    /* JADX WARN: Type inference failed for: r1v36, types: [c1.n] */
    public w(Context context, h3.i iVar) {
        i0.c cVar;
        super(context);
        final w wVar = this;
        wVar.f871d = 9205357640488583168L;
        int i4 = 1;
        wVar.f873e = true;
        wVar.f875f = new b1.m0();
        w1.e eVarA = o1.b.a(context);
        v.u0 u0Var = v.u0.f3366g;
        wVar.f877g = new v.h1(eVarA, u0Var);
        int i5 = Build.VERSION.SDK_INT;
        int i6 = 0;
        boolean z4 = i5 >= 35;
        wVar.f881i = z4;
        i1.c cVar2 = new i1.c();
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(cVar2);
        b1.b1 b1Var = new b1.b1() { // from class: androidx.compose.ui.platform.AndroidComposeView$bringIntoViewNode$1
            @Override // b1.b1
            public final l d() {
                return new e1();
            }

            @Override // b1.b1
            public final void e(l lVar) {
                ((e1) lVar).getClass();
            }

            public final boolean equals(Object obj) {
                return obj == this;
            }

            public final int hashCode() {
                return this.f152a.hashCode();
            }
        };
        wVar.f883j = new l0.h(wVar, wVar);
        wVar.f885k = iVar;
        wVar.f887l = new k0.a();
        wVar.f889m = new y1(0, false);
        h0.m mVarA = androidx.compose.ui.input.key.a.a(new s(wVar, i6));
        h0.m mVarA2 = androidx.compose.ui.input.rotary.a.a();
        wVar.f891n = new n0.k();
        ViewConfiguration.get(context);
        wVar.f893o = new a1();
        z0.l lVar = new z0.l();
        wVar.f895p = lVar;
        b1.k0 k0Var = new b1.k0(3);
        z0.z zVar = k0Var.f425x;
        z0.g0 g0Var = z0.g0.f3866a;
        if (!p3.g.a(zVar, g0Var)) {
            k0Var.f425x = g0Var;
            k0Var.B();
        }
        k0Var.W(wVar.getDensity());
        k0Var.a0(wVar.getViewConfiguration());
        k0Var.Z(androidx.compose.ui.layout.a.b(lVar).c(emptySemanticsElement).c(mVarA2).c(mVarA).c(((l0.h) wVar.getFocusOwner()).f1894e).c(wVar.m3getDragAndDropManager().f1856c).c(b1Var));
        wVar.f897q = k0Var;
        i.v vVar = i.m.f1551a;
        wVar.f899r = new i.v();
        wVar.getLayoutNodes();
        wVar.f901s = new j1.a();
        wVar.f903t = wVar;
        wVar.f905u = new i1.o(wVar.getRoot(), cVar2, wVar.getLayoutNodes());
        d0 d0Var = new d0(wVar);
        wVar.f907v = d0Var;
        wVar.f909w = new j0.c(wVar, new r(0, wVar, k0.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1, 0, 0));
        h hVar = new h();
        Object systemService = context.getSystemService("accessibility");
        p3.g.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        wVar.f910x = hVar;
        n0.e eVar = new n0.e();
        eVar.f2256b = wVar;
        eVar.f2257c = new Object();
        n0.c cVar3 = new n0.c(eVar);
        eVar.f2259e = cVar3;
        if (wVar.isAttachedToWindow()) {
            Context context2 = wVar.getContext();
            if (!eVar.f2255a) {
                context2.getApplicationContext().registerComponentCallbacks(cVar3);
                eVar.f2255a = true;
            }
        }
        wVar.addOnAttachStateChangeListener(new z(3, eVar));
        wVar.f912y = eVar;
        wVar.f914z = new i0.j();
        wVar.A = new ArrayList();
        wVar.D = new v0.c();
        b1.k0 root = wVar.getRoot();
        n0.e eVar2 = new n0.e();
        eVar2.f2256b = root;
        eVar2.f2257c = new v0.b(root.F.f378c);
        eVar2.f2258d = new a1.d(17);
        eVar2.f2259e = new b1.q();
        wVar.E = eVar2;
        wVar.F = q.f802f;
        wVar.G = g() ? new i0.a(wVar, wVar.getAutofillTree()) : null;
        if (g()) {
            AutofillManager autofillManagerE = i0.e(context.getSystemService(i0.i()));
            if (autofillManagerE == null) {
                throw b1.c.d("Autofill service could not be located.");
            }
            wVar = this;
            cVar = new i0.c(new a1.d(7, autofillManagerE), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
        } else {
            cVar = null;
        }
        wVar.H = cVar;
        wVar.J = new j(context);
        wVar.getClipboardManager();
        wVar.K = new i();
        wVar.L = new b1.t1(new s(wVar, i4));
        wVar.Q = new b1.y0(wVar.getRoot());
        long j4 = Integer.MAX_VALUE;
        wVar.R = (j4 & 4294967295L) | (j4 << 32);
        wVar.S = new int[]{0, 0};
        float[] fArrF = n0.v.f();
        wVar.T = n0.v.f();
        wVar.U = n0.v.f();
        wVar.V = -1L;
        wVar.f868a0 = 9187343241974906880L;
        wVar.f869b0 = v.y.k(null);
        t tVar = new t(wVar, i4);
        b1.m mVar = v.l2.f3262a;
        wVar.f870c0 = new v.e0(tVar);
        wVar.f874e0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: c1.l
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f731a.G();
            }
        };
        wVar.f876f0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: c1.m
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.f757a.G();
            }
        };
        wVar.f878g0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: c1.n
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z5) {
                this.f781a.f898q0.f960a.setValue(new t0.a(z5 ? 1 : 2));
            }
        };
        wVar.f880h0 = new e1.b(wVar.getView(), wVar);
        p1.c cVar4 = new p1.c();
        new AtomicReference(null);
        wVar.f882i0 = cVar4;
        wVar.f884j0 = new AtomicReference(null);
        wVar.getTextInputService();
        wVar.f886k0 = new n2();
        wVar.f888l0 = new n2();
        wVar.f890m0 = new v.h1(o.d.k(context), u0Var);
        wVar.f892n0 = i5 >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0;
        int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
        w1.i iVar2 = w1.i.f3639d;
        w1.i iVar3 = layoutDirection != 0 ? layoutDirection != 1 ? null : w1.i.f3640e : iVar2;
        wVar.f894o0 = v.y.k(iVar3 != null ? iVar3 : iVar2);
        wVar.f896p0 = new s0.b();
        wVar.f898q0 = new y1(wVar.isInTouchMode() ? 1 : 2);
        a1.b bVar = new a1.b();
        new x.e(new b1.e[16]);
        new x.e(new a1.d[16]);
        new x.e(new b1.k0[16]);
        new x.e(new a1.d[16]);
        wVar.f900r0 = bVar;
        wVar.f902s0 = new n2();
        wVar.f908v0 = new b1.d1(4);
        wVar.w0 = new i.b0();
        wVar.f915z0 = new u(wVar);
        wVar.A0 = new androidx.lifecycle.z(3, wVar);
        wVar.C0 = new t(wVar, 0);
        wVar.D0 = i5 < 29 ? new b1.d1(fArrF) : new g1();
        wVar.addOnAttachStateChangeListener(wVar.f909w);
        wVar.setWillNotDraw(false);
        wVar.setFocusable(true);
        if (i5 >= 26) {
            j0.f726a.a(wVar, 1, false);
        }
        wVar.setFocusableInTouchMode(true);
        wVar.setClipChildren(false);
        int i7 = h2.m.f1406a;
        if (wVar.getImportantForAccessibility() == 0) {
            wVar.setImportantForAccessibility(1);
        }
        wVar.setAccessibilityDelegate(d0Var.f1375b);
        wVar.setOnDragListener(wVar.m3getDragAndDropManager());
        wVar.getRoot().d(wVar);
        if (i5 >= 29) {
            f0.f715a.a(wVar);
        }
        if (z4) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
            wVar.f879h = view;
            wVar.addView(view, -1);
        }
        wVar.F0 = i5 >= 31 ? new y1(1, false) : null;
        n2 n2Var = new n2();
        v0.h.f3482a.getClass();
        wVar.H0 = n2Var;
    }

    public static boolean g() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final p get_viewTreeOwners() {
        return (p) this.f869b0.getValue();
    }

    public static void h(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt instanceof w) {
                ((w) childAt).u();
            } else if (childAt instanceof ViewGroup) {
                h((ViewGroup) childAt);
            }
        }
    }

    public static long i(int i4) {
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i4);
        if (mode == Integer.MIN_VALUE) {
            return (0 << 32) | size;
        }
        if (mode == 0) {
            return (0 << 32) | Integer.MAX_VALUE;
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j4 = size;
        return j4 | (j4 << 32);
    }

    public static View j(View view, int i4) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (p3.g.a(declaredMethod.invoke(view, null), Integer.valueOf(i4))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View viewJ = j(viewGroup.getChildAt(i5), i4);
                    if (viewJ != null) {
                        return viewJ;
                    }
                }
            }
        }
        return null;
    }

    public static void m(b1.k0 k0Var) {
        k0Var.A();
        x.e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            m((b1.k0) objArr[i5]);
        }
    }

    public static boolean o(MotionEvent motionEvent) {
        boolean z4 = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z4) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i4 = 1; i4 < pointerCount; i4++) {
                z4 = (Float.floatToRawIntBits(motionEvent.getX(i4)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i4)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !a2.f652a.a(motionEvent, i4));
                if (z4) {
                    break;
                }
            }
        }
        return z4;
    }

    private void setDensity(w1.c cVar) {
        this.f877g.setValue(cVar);
    }

    private void setFontFamilyResolver(o1.e eVar) {
        this.f890m0.setValue(eVar);
    }

    private void setLayoutDirection(w1.i iVar) {
        this.f894o0.setValue(iVar);
    }

    private final void set_viewTreeOwners(p pVar) {
        this.f869b0.setValue(pVar);
    }

    public final void A(MotionEvent motionEvent) {
        this.V = AnimationUtils.currentAnimationTimeMillis();
        f1 f1Var = this.D0;
        float[] fArr = this.T;
        f1Var.e(this, fArr);
        k0.n(fArr, this.U);
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        long jI = n0.v.i(fArr, (Float.floatToRawIntBits(x4) << 32) | (Float.floatToRawIntBits(y4) & 4294967295L));
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jI >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jI & 4294967295L));
        this.f868a0 = (Float.floatToRawIntBits(rawX) << 32) | (Float.floatToRawIntBits(rawY) & 4294967295L);
    }

    public final boolean B() {
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void C(b1.k0 k0Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (k0Var != null) {
            while (k0Var != null && k0Var.p() == b1.g0.f372d) {
                if (!this.P) {
                    b1.k0 k0VarR = k0Var.r();
                    if (k0VarR == null) {
                        break;
                    }
                    long j4 = k0VarR.F.f378c.f3856g;
                    int i4 = (int) (3 & j4);
                    int i5 = (((i4 & 2) >> 1) * 3) + ((i4 & 1) << 1);
                    int i6 = (1 << (i5 + 13)) - 1;
                    int i7 = ((int) (j4 >> 2)) & i6;
                    int i8 = i6 & ((int) (j4 >> 33));
                    if (i7 == (i8 == 0 ? Integer.MAX_VALUE : i8 - 1)) {
                        int i9 = (1 << (18 - i5)) - 1;
                        int i10 = ((int) (j4 >> (i5 + 15))) & i9;
                        int i11 = ((int) (j4 >> (i5 + 46))) & i9;
                        if (i10 == (i11 != 0 ? i11 - 1 : Integer.MAX_VALUE)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                k0Var = k0Var.r();
            }
            if (k0Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    public final long D(long j4) {
        z();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32)) - Float.intBitsToFloat((int) (this.f868a0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L)) - Float.intBitsToFloat((int) (this.f868a0 & 4294967295L));
        return n0.v.i(this.U, (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public final int E(MotionEvent motionEvent) {
        Object obj;
        if (this.E0) {
            this.E0 = false;
            int metaState = motionEvent.getMetaState();
            this.f889m.getClass();
            l2.f756a.setValue(new v0.m(metaState));
        }
        v0.c cVar = this.D;
        b1.d1 d1VarA = cVar.a(motionEvent, this);
        n0.e eVar = this.E;
        if (d1VarA == null) {
            if (!eVar.f2255a) {
                i.p pVar = (i.p) ((a1.d) eVar.f2258d).f37e;
                int i4 = pVar.f1562g;
                Object[] objArr = pVar.f1561f;
                for (int i5 = 0; i5 < i4; i5++) {
                    objArr[i5] = null;
                }
                pVar.f1562g = 0;
                pVar.f1559d = false;
                ((v0.b) eVar.f2257c).c();
            }
            return 0;
        }
        List list = (List) d1VarA.f334e;
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                int i6 = size - 1;
                obj = list.get(size);
                if (((v0.l) obj).f3505e) {
                    break;
                }
                if (i6 < 0) {
                    break;
                }
                size = i6;
            }
            obj = null;
        } else {
            obj = null;
        }
        v0.l lVar = (v0.l) obj;
        if (lVar != null) {
            this.f871d = lVar.f3504d;
        }
        int iD = eVar.d(d1VarA, this, p(motionEvent));
        d1VarA.f335f = null;
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iD & 1) != 0) {
            return iD;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        cVar.f3463c.delete(pointerId);
        cVar.f3462b.delete(pointerId);
        return iD;
    }

    public final void F(MotionEvent motionEvent, int i4, long j4, boolean z4) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i4 != 9 && i4 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i5 = 0; i5 < pointerCount; i5++) {
            pointerPropertiesArr[i5] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i6 = 0; i6 < pointerCount; i6++) {
            pointerCoordsArr[i6] = new MotionEvent.PointerCoords();
        }
        int i7 = 0;
        while (i7 < pointerCount) {
            int i8 = ((actionIndex < 0 || i7 < actionIndex) ? 0 : 1) + i7;
            motionEvent.getPointerProperties(i8, pointerPropertiesArr[i7]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i7];
            motionEvent.getPointerCoords(i8, pointerCoords);
            float f4 = pointerCoords.x;
            long jR = r((Float.floatToRawIntBits(pointerCoords.y) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jR >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jR & 4294967295L));
            i7++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j4 : motionEvent.getDownTime(), j4, i4, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z4 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        b1.d1 d1VarA = this.D.a(motionEventObtain, this);
        p3.g.b(d1VarA);
        this.E.d(d1VarA, this, true);
        motionEventObtain.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G() {
        /*
            r18 = this;
            r0 = r18
            int[] r1 = r0.S
            r0.getLocationOnScreen(r1)
            long r2 = r0.R
            r4 = 32
            long r5 = r2 >> r4
            int r5 = (int) r5
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r6
            int r2 = (int) r2
            r3 = 0
            r8 = r1[r3]
            r9 = 1
            if (r5 != r8) goto L27
            r10 = r1[r9]
            if (r2 != r10) goto L27
            long r10 = r0.V
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L44
        L27:
            r1 = r1[r9]
            long r10 = (long) r8
            long r10 = r10 << r4
            long r12 = (long) r1
            long r12 = r12 & r6
            long r10 = r10 | r12
            r0.R = r10
            r1 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r1) goto L44
            if (r2 == r1) goto L44
            b1.k0 r1 = r0.getRoot()
            b1.n0 r1 = r1.G
            b1.a1 r1 = r1.f469p
            r1.U()
            r1 = r9
            goto L45
        L44:
            r1 = r3
        L45:
            r0.z()
            android.view.View r2 = r0.G0
            if (r2 != 0) goto L52
            android.view.View r2 = r0.getRootView()
            r0.G0 = r2
        L52:
            j1.a r5 = r0.getRectManager()
            long r10 = r0.R
            long r12 = r0.f868a0
            long r12 = o.d.x(r12)
            int r8 = r2.getWidth()
            int r2 = r2.getHeight()
            r5.getClass()
            float[] r14 = r0.T
            int r15 = r3.a.d(r14)
            j1.b r3 = r5.f1794b
            r15 = r15 & 2
            if (r15 != 0) goto L78
        L75:
            r16 = r6
            goto L7a
        L78:
            r14 = 0
            goto L75
        L7a:
            long r6 = r3.f1805c
            boolean r6 = o1.b.j(r12, r6)
            if (r6 != 0) goto L86
            r3.f1805c = r12
            r6 = r9
            goto L87
        L86:
            r6 = 0
        L87:
            long r12 = r3.f1806d
            boolean r7 = o1.b.j(r10, r12)
            if (r7 != 0) goto L92
            r3.f1806d = r10
            r6 = r9
        L92:
            if (r14 == 0) goto L95
            r6 = r9
        L95:
            long r7 = (long) r8
            long r7 = r7 << r4
            long r10 = (long) r2
            long r10 = r10 & r16
            long r7 = r7 | r10
            long r10 = r3.f1807e
            int r2 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r2 == 0) goto La4
            r3.f1807e = r7
            r6 = r9
        La4:
            if (r6 != 0) goto Lad
            boolean r2 = r5.f1797e
            if (r2 == 0) goto Lab
            goto Lad
        Lab:
            r3 = 0
            goto Lae
        Lad:
            r3 = r9
        Lae:
            r5.f1797e = r3
            b1.y0 r2 = r0.Q
            r2.a(r1)
            j1.a r1 = r0.getRectManager()
            r1.b()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.w.G():void");
    }

    public final void H(float f4) {
        if (this.f881i) {
            if (f4 > 0.0f) {
                if (Float.isNaN(this.f911x0) || f4 > this.f911x0) {
                    this.f911x0 = f4;
                    return;
                }
                return;
            }
            if (f4 < 0.0f) {
                if (Float.isNaN(this.f913y0) || f4 < this.f913y0) {
                    this.f913y0 = f4;
                }
            }
        }
    }

    @Override // androidx.lifecycle.f
    public final void a(androidx.lifecycle.u uVar) {
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(k0.l());
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        i1.i iVarT;
        o3.c cVar;
        if (g()) {
            int i4 = 0;
            i0.c cVar2 = this.H;
            if (cVar2 != null) {
                int size = sparseArray.size();
                for (int i5 = 0; i5 < size; i5++) {
                    int iKeyAt = sparseArray.keyAt(i5);
                    AutofillValue autofillValueF = i0.f(sparseArray.get(iKeyAt));
                    if (autofillValueF.isText()) {
                        b1.k0 k0Var = (b1.k0) cVar2.f1615b.f1682c.b(iKeyAt);
                        if (k0Var != null && (iVarT = k0Var.t()) != null) {
                            Object objG = iVarT.f1665d.g(i1.h.f1644f);
                            if (objG == null) {
                                objG = null;
                            }
                            i1.a aVar = (i1.a) objG;
                            if (aVar != null && (cVar = (o3.c) aVar.f1631b) != null) {
                            }
                        }
                    } else if (autofillValueF.isDate()) {
                        Log.w("ComposeAutofillManager", "Auto filling Date fields is not yet supported.");
                    } else if (autofillValueF.isList()) {
                        Log.w("ComposeAutofillManager", "Auto filling dropdown lists is not yet supported.");
                    } else if (autofillValueF.isToggle()) {
                        Log.w("ComposeAutofillManager", "Auto filling toggle fields are not yet supported.");
                    }
                }
            }
            i0.a aVar2 = this.G;
            if (aVar2 != null) {
                i0.j jVar = (i0.j) aVar2.f1609b;
                if (jVar.f1624a.isEmpty()) {
                    return;
                }
                int size2 = sparseArray.size();
                while (i4 < size2) {
                    int iKeyAt2 = sparseArray.keyAt(i4);
                    AutofillValue autofillValueF2 = i0.f(sparseArray.get(iKeyAt2));
                    if (autofillValueF2.isText()) {
                        autofillValueF2.getTextValue().toString();
                        if (jVar.f1624a.get(Integer.valueOf(iKeyAt2)) != null) {
                            throw new ClassCastException();
                        }
                    } else {
                        if (autofillValueF2.isDate()) {
                            throw new d3.g("An operation is not implemented: b/138604541: Add onFill() callback for date");
                        }
                        if (autofillValueF2.isList()) {
                            throw new d3.g("An operation is not implemented: b/138604541: Add onFill() callback for list");
                        }
                        if (autofillValueF2.isToggle()) {
                            throw new d3.g("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                        }
                    }
                    i4++;
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i4) {
        this.f907v.d(this.f871d, false);
        return false;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i4) {
        this.f907v.d(this.f871d, true);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            m(getRoot());
        }
        s(true);
        f0.p.k().m();
        this.C = true;
        n0.k kVar = this.f891n;
        n0.a aVar = kVar.f2265a;
        Canvas canvas2 = aVar.f2249a;
        aVar.f2249a = canvas;
        getRoot().i(aVar, null);
        kVar.f2265a.f2249a = canvas2;
        ArrayList arrayList = this.A;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((w1) ((b1.q1) arrayList.get(i4))).f();
            }
        }
        int i5 = j2.f728d;
        arrayList.clear();
        this.C = false;
        ArrayList arrayList2 = this.B;
        if (arrayList2 != null) {
            arrayList.addAll(arrayList2);
            arrayList2.clear();
        }
        if (this.f881i) {
            d1.a(this, this.f911x0);
            View view = this.f879h;
            if (view == null) {
                p3.g.i("frameRateCategoryView");
                throw null;
            }
            d1.a(view, this.f913y0);
            if (!Float.isNaN(this.f913y0)) {
                view.invalidate();
                drawChild(canvas, view, getDrawingTime());
            }
            this.f911x0 = Float.NaN;
            this.f913y0 = Float.NaN;
        }
        getRectManager().b();
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        b1.g1 g1Var;
        x0.a aVar;
        int size;
        b1.g1 g1Var2;
        h0.l lVarE;
        b1.g1 g1Var3;
        if (this.B0) {
            androidx.lifecycle.z zVar = this.A0;
            removeCallbacks(zVar);
            if (motionEvent.getActionMasked() == 8) {
                this.B0 = false;
            } else {
                zVar.run();
            }
        }
        if (o(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() != 8) {
            if (!motionEvent.isFromSource(2)) {
                float x4 = motionEvent.getX();
                float y4 = motionEvent.getY();
                Float.floatToRawIntBits(x4);
                Float.floatToRawIntBits(y4);
                motionEvent.getEventTime();
                motionEvent.getActionMasked();
                l0.h hVar = (l0.h) getFocusOwner();
                if (hVar.f1893d.f1888e) {
                    System.out.println((Object) "FocusRelatedWarning: Dispatching indirect touch event while the focus system is invalidated.");
                } else {
                    l0.m mVarG = l0.d.g(hVar.f1892c);
                    if (mVarG != null) {
                        if (!mVarG.f1354d.f1367q) {
                            y0.a.b("visitAncestors called on an unattached node");
                        }
                        h0.l lVar = mVarG.f1354d;
                        b1.k0 k0VarP = b1.l.p(mVarG);
                        while (k0VarP != null) {
                            if ((k0VarP.F.f381f.f1357g & 2097152) != 0) {
                                while (lVar != null) {
                                    if ((lVar.f1356f & 2097152) != 0) {
                                        h0.l lVarE2 = lVar;
                                        x.e eVar = null;
                                        while (lVarE2 != null) {
                                            if ((lVarE2.f1356f & 2097152) != 0 && (lVarE2 instanceof b1.k)) {
                                                int i4 = 0;
                                                for (h0.l lVar2 = null; lVar2 != null; lVar2 = lVar2.f1359i) {
                                                    if ((lVar2.f1356f & 2097152) != 0) {
                                                        i4++;
                                                        if (i4 == 1) {
                                                            lVarE2 = lVar2;
                                                        } else {
                                                            if (eVar == null) {
                                                                eVar = new x.e(new h0.l[16]);
                                                            }
                                                            if (lVarE2 != null) {
                                                                eVar.b(lVarE2);
                                                                lVarE2 = null;
                                                            }
                                                            eVar.b(lVar2);
                                                        }
                                                    }
                                                }
                                                if (i4 == 1) {
                                                }
                                            }
                                            lVarE2 = b1.l.e(eVar);
                                        }
                                    }
                                    lVar = lVar.f1358h;
                                }
                            }
                            k0VarP = k0VarP.r();
                            lVar = (k0VarP == null || (g1Var = k0VarP.F) == null) ? null : g1Var.f380e;
                        }
                    }
                }
            }
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (!motionEvent.isFromSource(4194304)) {
            return (l(motionEvent) & 1) != 0;
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        motionEvent.getAxisValue(26);
        Context context = getContext();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            Method method = h2.n.f1409a;
            e1.c.c(viewConfiguration);
        } else {
            h2.n.a(viewConfiguration, context);
        }
        Context context2 = getContext();
        if (i5 >= 26) {
            e1.c.b(viewConfiguration);
        } else {
            h2.n.a(viewConfiguration, context2);
        }
        motionEvent.getEventTime();
        motionEvent.getDeviceId();
        l0.h hVar2 = (l0.h) getFocusOwner();
        if (hVar2.f1893d.f1888e) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        l0.m mVarG2 = l0.d.g(hVar2.f1892c);
        if (mVarG2 != null) {
            if (!mVarG2.f1354d.f1367q) {
                y0.a.b("visitAncestors called on an unattached node");
            }
            h0.l lVar3 = mVarG2.f1354d;
            b1.k0 k0VarP2 = b1.l.p(mVarG2);
            loop0: while (true) {
                if (k0VarP2 == null) {
                    lVarE = null;
                    break;
                }
                if ((k0VarP2.F.f381f.f1357g & 16384) != 0) {
                    while (lVar3 != null) {
                        if ((lVar3.f1356f & 16384) != 0) {
                            lVarE = lVar3;
                            x.e eVar2 = null;
                            while (lVarE != null) {
                                if (lVarE instanceof x0.a) {
                                    break loop0;
                                }
                                if ((lVarE.f1356f & 16384) != 0 && (lVarE instanceof b1.k)) {
                                    int i6 = 0;
                                    for (h0.l lVar4 = null; lVar4 != null; lVar4 = lVar4.f1359i) {
                                        if ((lVar4.f1356f & 16384) != 0) {
                                            i6++;
                                            if (i6 == 1) {
                                                lVarE = lVar4;
                                            } else {
                                                if (eVar2 == null) {
                                                    eVar2 = new x.e(new h0.l[16]);
                                                }
                                                if (lVarE != null) {
                                                    eVar2.b(lVarE);
                                                    lVarE = null;
                                                }
                                                eVar2.b(lVar4);
                                            }
                                        }
                                    }
                                    if (i6 == 1) {
                                    }
                                }
                                lVarE = b1.l.e(eVar2);
                            }
                        }
                        lVar3 = lVar3.f1358h;
                    }
                }
                k0VarP2 = k0VarP2.r();
                lVar3 = (k0VarP2 == null || (g1Var3 = k0VarP2.F) == null) ? null : g1Var3.f380e;
            }
            aVar = (x0.a) lVarE;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            x0.a aVar2 = aVar;
            if (!aVar2.f1354d.f1367q) {
                y0.a.b("visitAncestors called on an unattached node");
            }
            h0.l lVar5 = aVar2.f1354d.f1358h;
            b1.k0 k0VarP3 = b1.l.p(aVar);
            ArrayList arrayList = null;
            while (k0VarP3 != null) {
                if ((k0VarP3.F.f381f.f1357g & 16384) != 0) {
                    while (lVar5 != null) {
                        if ((lVar5.f1356f & 16384) != 0) {
                            h0.l lVarE3 = lVar5;
                            x.e eVar3 = null;
                            while (lVarE3 != null) {
                                if (lVarE3 instanceof x0.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(lVarE3);
                                } else if ((lVarE3.f1356f & 16384) != 0 && (lVarE3 instanceof b1.k)) {
                                    int i7 = 0;
                                    for (h0.l lVar6 = null; lVar6 != null; lVar6 = lVar6.f1359i) {
                                        if ((lVar6.f1356f & 16384) != 0) {
                                            i7++;
                                            if (i7 == 1) {
                                                lVarE3 = lVar6;
                                            } else {
                                                if (eVar3 == null) {
                                                    eVar3 = new x.e(new h0.l[16]);
                                                }
                                                if (lVarE3 != null) {
                                                    eVar3.b(lVarE3);
                                                    lVarE3 = null;
                                                }
                                                eVar3.b(lVar6);
                                            }
                                        }
                                    }
                                    if (i7 == 1) {
                                    }
                                }
                                lVarE3 = b1.l.e(eVar3);
                            }
                        }
                        lVar5 = lVar5.f1358h;
                    }
                }
                k0VarP3 = k0VarP3.r();
                lVar5 = (k0VarP3 == null || (g1Var2 = k0VarP3.F) == null) ? null : g1Var2.f380e;
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i8 = size - 1;
                    ((x0.a) arrayList.get(size)).getClass();
                    if (i8 < 0) {
                        break;
                    }
                    size = i8;
                }
            }
            h0.l lVarE4 = aVar2.f1354d;
            x.e eVar4 = null;
            while (lVarE4 != null) {
                if (lVarE4 instanceof x0.a) {
                } else if ((lVarE4.f1356f & 16384) != 0 && (lVarE4 instanceof b1.k)) {
                    int i9 = 0;
                    for (h0.l lVar7 = null; lVar7 != null; lVar7 = lVar7.f1359i) {
                        if ((lVar7.f1356f & 16384) != 0) {
                            i9++;
                            if (i9 == 1) {
                                lVarE4 = lVar7;
                            } else {
                                if (eVar4 == null) {
                                    eVar4 = new x.e(new h0.l[16]);
                                }
                                if (lVarE4 != null) {
                                    eVar4.b(lVarE4);
                                    lVarE4 = null;
                                }
                                eVar4.b(lVar7);
                            }
                        }
                    }
                    if (i9 == 1) {
                    }
                }
                lVarE4 = b1.l.e(eVar4);
            }
            if (!super.dispatchGenericMotionEvent(motionEvent)) {
                h0.l lVarE5 = aVar2.f1354d;
                x.e eVar5 = null;
                while (lVarE5 != null) {
                    if (lVarE5 instanceof x0.a) {
                    } else if ((lVarE5.f1356f & 16384) != 0 && (lVarE5 instanceof b1.k)) {
                        int i10 = 0;
                        for (h0.l lVar8 = null; lVar8 != null; lVar8 = lVar8.f1359i) {
                            if ((lVar8.f1356f & 16384) != 0) {
                                i10++;
                                if (i10 == 1) {
                                    lVarE5 = lVar8;
                                } else {
                                    if (eVar5 == null) {
                                        eVar5 = new x.e(new h0.l[16]);
                                    }
                                    if (lVarE5 != null) {
                                        eVar5.b(lVarE5);
                                        lVarE5 = null;
                                    }
                                    eVar5.b(lVar8);
                                }
                            }
                        }
                        if (i10 == 1) {
                        }
                    }
                    lVarE5 = b1.l.e(eVar5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        q qVar = ((x0.a) arrayList.get(i11)).f3745r;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x010a, code lost:
    
        r5.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(r24);
        r5 = r2.f686e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0113, code lost:
    
        if (r5 != r14) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0116, code lost:
    
        r2.f686e = r14;
        c1.d0.s(r2, r14, 128, null, 12);
        c1.d0.s(r2, r5, 256, null, 12);
     */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.w.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return ((l0.h) getFocusOwner()).d(keyEvent, new b1.j0(2, this, keyEvent));
        }
        int metaState = keyEvent.getMetaState();
        this.f889m.getClass();
        l2.f756a.setValue(new v0.m(metaState));
        return ((l0.h) getFocusOwner()).d(keyEvent, l0.f.f1889e) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        b1.g1 g1Var;
        if (isFocused()) {
            l0.h hVar = (l0.h) getFocusOwner();
            if (hVar.f1893d.f1888e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                l0.m mVarG = l0.d.g(hVar.f1892c);
                if (mVarG != null) {
                    if (!mVarG.f1354d.f1367q) {
                        y0.a.b("visitAncestors called on an unattached node");
                    }
                    h0.l lVar = mVarG.f1354d;
                    b1.k0 k0VarP = b1.l.p(mVarG);
                    while (k0VarP != null) {
                        if ((k0VarP.F.f381f.f1357g & 131072) != 0) {
                            while (lVar != null) {
                                if ((lVar.f1356f & 131072) != 0) {
                                    h0.l lVarE = lVar;
                                    x.e eVar = null;
                                    while (lVarE != null) {
                                        if ((lVarE.f1356f & 131072) != 0 && (lVarE instanceof b1.k)) {
                                            int i4 = 0;
                                            for (h0.l lVar2 = null; lVar2 != null; lVar2 = lVar2.f1359i) {
                                                if ((lVar2.f1356f & 131072) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        lVarE = lVar2;
                                                    } else {
                                                        if (eVar == null) {
                                                            eVar = new x.e(new h0.l[16]);
                                                        }
                                                        if (lVarE != null) {
                                                            eVar.b(lVarE);
                                                            lVarE = null;
                                                        }
                                                        eVar.b(lVar2);
                                                    }
                                                }
                                            }
                                            if (i4 == 1) {
                                            }
                                        }
                                        lVarE = b1.l.e(eVar);
                                    }
                                }
                                lVar = lVar.f1358h;
                            }
                        }
                        k0VarP = k0VarP.r();
                        lVar = (k0VarP == null || (g1Var = k0VarP.F) == null) ? null : g1Var.f380e;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            e0.f713a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.B0) {
            androidx.lifecycle.z zVar = this.A0;
            removeCallbacks(zVar);
            MotionEvent motionEvent2 = this.f904t0;
            p3.g.b(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.B0 = false;
            } else {
                zVar.run();
            }
        }
        if (!o(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || q(motionEvent))) {
            int iL = l(motionEvent);
            if ((iL & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((iL & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i4) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return j(this, i4);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i4));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i4) {
        m0.c cVarD;
        if (view == null || this.Q.f565c) {
            return super.focusSearch(view, i4);
        }
        Object obj = s1.f824f.get();
        p3.g.b(obj);
        View viewB = ((s1) obj).b(this, view, i4);
        if (view == this) {
            l0.m mVarG = l0.d.g(((l0.h) getFocusOwner()).f1892c);
            cVarD = mVarG != null ? l0.d.j(mVarG) : null;
            if (cVarD == null) {
                cVarD = l0.d.d(view, this);
            }
        } else {
            cVarD = l0.d.d(view, this);
        }
        l0.b bVarA = l0.d.A(i4);
        int i5 = bVarA != null ? bVarA.f1882a : 6;
        p3.n nVar = new p3.n();
        if (((l0.h) getFocusOwner()).e(i5, cVarD, new b1.a(2, nVar)) != null) {
            Object obj2 = nVar.f2530d;
            if (obj2 != null) {
                if (viewB != null) {
                    if (i5 == 1 || i5 == 2) {
                        return super.focusSearch(view, i4);
                    }
                    if (l0.d.o(l0.d.j((l0.m) obj2), l0.d.d(viewB, this), cVarD, i5)) {
                    }
                }
                return this;
            }
            if (viewB == null) {
            }
            return viewB;
        }
        return view;
    }

    public final b1 getAndroidViewsHandler$ui_release() {
        if (this.N == null) {
            b1 b1Var = new b1(getContext());
            this.N = b1Var;
            addView(b1Var, -1);
            requestLayout();
        }
        b1 b1Var2 = this.N;
        p3.g.b(b1Var2);
        return b1Var2;
    }

    public i0.f getAutofill() {
        return this.G;
    }

    public i0.i getAutofillManager() {
        return this.H;
    }

    public i0.j getAutofillTree() {
        return this.f914z;
    }

    public final o3.c getConfigurationChangeObserver() {
        return this.F;
    }

    public final j0.c getContentCaptureManager$ui_release() {
        return this.f909w;
    }

    public h3.i getCoroutineContext() {
        return this.f885k;
    }

    public w1.c getDensity() {
        return (w1.c) this.f877g.getValue();
    }

    public m0.c getEmbeddedViewFocusRect() {
        if (isFocused()) {
            l0.m mVarG = l0.d.g(((l0.h) getFocusOwner()).f1892c);
            if (mVarG != null) {
                return l0.d.j(mVarG);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return l0.d.d(viewFindFocus, this);
        }
        return null;
    }

    public l0.g getFocusOwner() {
        return this.f883j;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        m0.c embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.f2137a);
            rect.top = Math.round(embeddedViewFocusRect.f2138b);
            rect.right = Math.round(embeddedViewFocusRect.f2139c);
            rect.bottom = Math.round(embeddedViewFocusRect.f2140d);
            return;
        }
        if (p3.g.a(((l0.h) getFocusOwner()).e(6, null, q.f803g), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    public o1.e getFontFamilyResolver() {
        return (o1.e) this.f890m0.getValue();
    }

    public o1.d getFontLoader() {
        return this.f888l0;
    }

    public n0.n getGraphicsContext() {
        return this.f912y;
    }

    public s0.a getHapticFeedBack() {
        return this.f896p0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.Q.f564b.s();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public t0.b getInputModeManager() {
        return this.f898q0;
    }

    public final z0.l getInsetsListener() {
        return this.f895p;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.V;
    }

    @Override // android.view.View, android.view.ViewParent
    public w1.i getLayoutDirection() {
        return (w1.i) this.f894o0.getValue();
    }

    public long getMeasureIteration() {
        b1.y0 y0Var = this.Q;
        if (!y0Var.f565c) {
            y0.a.a("measureIteration should be only used during the measure/layout pass");
        }
        return y0Var.f569g;
    }

    public a1.b getModifierLocalManager() {
        return this.f900r0;
    }

    public z0.c0 getPlacementScope() {
        int i4 = z0.f0.f3864b;
        return new z0.w(1, this);
    }

    public v0.i getPointerIconService() {
        return this.H0;
    }

    public j1.a getRectManager() {
        return this.f901s;
    }

    public b1.k0 getRoot() {
        return this.f897q;
    }

    public b1.x1 getRootForTest() {
        return this.f903t;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        y1 y1Var;
        if (Build.VERSION.SDK_INT < 31 || (y1Var = this.F0) == null) {
            return false;
        }
        return ((Boolean) y1Var.f960a.getValue()).booleanValue();
    }

    public i1.o getSemanticsOwner() {
        return this.f905u;
    }

    public b1.m0 getSharedDrawScope() {
        return this.f875f;
    }

    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? c1.f675a.a(this) : this.M;
    }

    public b1.t1 getSnapshotObserver() {
        return this.L;
    }

    public d2 getSoftwareKeyboardController() {
        return this.f886k0;
    }

    public p1.c getTextInputService() {
        return this.f882i0;
    }

    public e2 getTextToolbar() {
        return this.f902s0;
    }

    public final b1.w1 getUncaughtExceptionHandler$ui_release() {
        return null;
    }

    public h2 getViewConfiguration() {
        return this.f893o;
    }

    public final p getViewTreeOwners() {
        return (p) this.f870c0.getValue();
    }

    public k2 getWindowInfo() {
        return this.f889m;
    }

    public final i0.c get_autofillManager$ui_release() {
        return this.H;
    }

    public final void k(b1.k0 k0Var, boolean z4) {
        this.Q.d(k0Var, z4);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int l(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.w.l(android.view.MotionEvent):int");
    }

    public final void n(b1.k0 k0Var) {
        this.Q.m(k0Var, false);
        x.e eVarV = k0Var.v();
        Object[] objArr = eVarV.f3741d;
        int i4 = eVarV.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            n((b1.k0) objArr[i5]);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.Collection] */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        androidx.lifecycle.w wVarA;
        androidx.lifecycle.u uVar;
        i0.a aVar;
        super.onAttachedToWindow();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 30) {
            setShowLayoutBounds(k0.l());
        }
        this.f895p.onViewAttachedToWindow(this);
        if (i4 > 28) {
            if (M0 == null) {
                o oVar = new o();
                M0 = oVar;
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                try {
                    if (I0 == null) {
                        I0 = Class.forName("android.os.SystemProperties");
                    }
                    if (K0 == null) {
                        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                        Class cls = I0;
                        K0 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                    }
                    Method method = K0;
                    if (method != null) {
                        method.invoke(null, oVar);
                    }
                } catch (Throwable unused) {
                }
                StrictMode.setVmPolicy(vmPolicy);
            }
            i.b0 b0Var = L0;
            synchronized (b0Var) {
                b0Var.a(this);
            }
        }
        this.f889m.f960a.setValue(Boolean.valueOf(hasWindowFocus()));
        this.f889m.getClass();
        this.f889m.getClass();
        n(getRoot());
        m(getRoot());
        f0.z zVar = getSnapshotObserver().f519a;
        a4.v vVar = zVar.f1243d;
        f0.p.f(f0.p.f1207a);
        synchronized (f0.p.f1209c) {
            f0.p.f1214h = e3.m.e0(f0.p.f1214h, vVar);
        }
        zVar.f1247h = new b.t(vVar);
        if (g() && (aVar = this.G) != null) {
            i0.h hVar = i0.h.f1623a;
            hVar.getClass();
            ((AutofillManager) aVar.f1610c).registerCallback(i0.d(hVar));
        }
        androidx.lifecycle.u uVarC = androidx.lifecycle.k0.c(this);
        v2.e eVarK = o1.b.k(this);
        p viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (uVarC != null && eVarK != null && (uVarC != (uVar = viewTreeOwners.f792a) || eVarK != uVar))) {
            if (uVarC == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (eVarK == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (wVarA = viewTreeOwners.f792a.a()) != null) {
                wVarA.f(this);
            }
            uVarC.a().a(this);
            p pVar = new p(uVarC, eVarK);
            set_viewTreeOwners(pVar);
            o3.c cVar = this.f872d0;
            if (cVar != null) {
                cVar.h(pVar);
            }
            this.f872d0 = null;
        }
        this.f898q0.f960a.setValue(new t0.a(isInTouchMode() ? 1 : 2));
        p viewTreeOwners2 = getViewTreeOwners();
        androidx.lifecycle.w wVarA2 = viewTreeOwners2 != null ? viewTreeOwners2.f792a.a() : null;
        if (wVarA2 == null) {
            throw b1.c.d("No lifecycle owner exists");
        }
        wVarA2.a(this);
        wVarA2.a(this.f909w);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f874e0);
        getViewTreeObserver().addOnScrollChangedListener(this.f876f0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f878g0);
        if (Build.VERSION.SDK_INT >= 31) {
            h0.f723a.b(this);
        }
        i0.c cVar2 = this.H;
        if (cVar2 != null) {
            ((l0.h) getFocusOwner()).f1896g.a(cVar2);
            getSemanticsOwner().f1683d.a(cVar2);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        if (this.f884j0.get() != null) {
            throw new ClassCastException();
        }
        this.f880h0.getClass();
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(o1.b.a(getContext()));
        this.f889m.getClass();
        int i4 = Build.VERSION.SDK_INT;
        if ((i4 >= 31 ? configuration.fontWeightAdjustment : 0) != this.f892n0) {
            this.f892n0 = i4 >= 31 ? configuration.fontWeightAdjustment : 0;
            setFontFamilyResolver(o.d.k(getContext()));
        }
        this.F.h(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.f884j0.get() != null) {
            throw new ClassCastException();
        }
        this.f880h0.getClass();
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        i1.m mVar;
        String strA;
        j0.c cVar = this.f909w;
        cVar.getClass();
        int i4 = 0;
        for (long j4 : jArr) {
            i1.n nVar = (i1.n) cVar.g().b((int) j4);
            if (nVar != null && (mVar = nVar.f1678a) != null) {
                k.k();
                ViewTranslationRequest.Builder builderG = k.g(cVar.f1771d.getAutofillId(), mVar.f1677g);
                Object objG = mVar.f1674d.f1665d.g(i1.r.f1727y);
                if (objG == null) {
                    objG = null;
                }
                List list = (List) objG;
                if (list != null && (strA = y1.a.a(list, "\n", null, 62)) != null) {
                    builderG.setValue("android:text", TranslationRequestValue.forText(new l1.e(strA, i4)));
                    consumer.accept(builderG.build());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        i0.a aVar;
        super.onDetachedFromWindow();
        this.f895p.onViewDetachedFromWindow(this);
        if (this.f881i) {
            View view = this.f879h;
            if (view == null) {
                p3.g.i("frameRateCategoryView");
                throw null;
            }
            removeView(view);
        }
        if (Build.VERSION.SDK_INT > 28) {
            i.b0 b0Var = L0;
            synchronized (b0Var) {
                b0Var.i(this);
            }
        }
        b1.t1 snapshotObserver = getSnapshotObserver();
        b.t tVar = snapshotObserver.f519a.f1247h;
        if (tVar != null) {
            tVar.b();
        }
        f0.z zVar = snapshotObserver.f519a;
        synchronized (zVar.f1246g) {
            x.e eVar = zVar.f1245f;
            Object[] objArr = eVar.f3741d;
            int i4 = eVar.f3743f;
            for (int i5 = 0; i5 < i4; i5++) {
                f0.y yVar = (f0.y) objArr[i5];
                yVar.f1232e.a();
                yVar.f1233f.a();
                yVar.f1238k.a();
                yVar.f1239l.clear();
            }
        }
        this.f889m.getClass();
        p viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.w wVarA = viewTreeOwners != null ? viewTreeOwners.f792a.a() : null;
        if (wVarA == null) {
            throw b1.c.d("No lifecycle owner exists");
        }
        wVarA.f(this.f909w);
        wVarA.f(this);
        if (g() && (aVar = this.G) != null) {
            i0.h hVar = i0.h.f1623a;
            hVar.getClass();
            ((AutofillManager) aVar.f1610c).unregisterCallback(i0.d(hVar));
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f874e0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f876f0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f878g0);
        if (Build.VERSION.SDK_INT >= 31) {
            h0.f723a.a(this);
        }
        i0.c cVar = this.H;
        if (cVar != null) {
            getSemanticsOwner().f1683d.i(cVar);
            ((l0.h) getFocusOwner()).f1896g.i(cVar);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z4, int i4, Rect rect) {
        super.onFocusChanged(z4, i4, rect);
        if (z4 || hasFocus()) {
            return;
        }
        l0.d.e(((l0.h) getFocusOwner()).f1892c, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i4, int i5, int i6, int i7) {
        this.V = 0L;
        this.Q.h(this.C0);
        this.O = null;
        G();
        if (this.N != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i6 - i4, i7 - i5);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i4, int i5) {
        b1.y0 y0Var = this.Q;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                n(getRoot());
            }
            long jI = i(i4);
            int i6 = (int) (jI >>> 32);
            int i7 = (int) (jI & 4294967295L);
            long jI2 = i(i5);
            int i8 = (int) (4294967295L & jI2);
            int i9 = 262142;
            int iMin = Math.min((int) (jI2 >>> 32), 262142);
            int iMin2 = Integer.MAX_VALUE;
            int iMin3 = i8 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i8, 262142);
            int i10 = iMin3 == Integer.MAX_VALUE ? iMin : iMin3;
            if (i10 >= 8191) {
                if (i10 < 32767) {
                    i9 = 65534;
                } else if (i10 < 65535) {
                    i9 = 32766;
                } else {
                    if (i10 >= 262143) {
                        w1.b.h(i10);
                        throw new d3.d();
                    }
                    i9 = 8190;
                }
            }
            if (i7 != Integer.MAX_VALUE) {
                iMin2 = Math.min(i9, i7);
            }
            long jA = w1.b.a(Math.min(i9, i6), iMin2, iMin, iMin3);
            w1.a aVar = this.O;
            if (aVar == null) {
                this.O = new w1.a(jA);
                this.P = false;
            } else if (!w1.a.b(aVar.f3628a, jA)) {
                this.P = true;
            }
            y0Var.n(jA);
            y0Var.i();
            setMeasuredDimension(getRoot().G.f469p.f3853d, getRoot().G.f469p.f3854e);
            if (this.N != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().G.f469p.f3853d, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().G.f469p.f3854e, 1073741824));
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onProvideAutofillVirtualStructure(android.view.ViewStructure r12, int r13) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.w.onProvideAutofillVirtualStructure(android.view.ViewStructure, int):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i4) {
        int toolType = motionEvent.getToolType(i4);
        if (!motionEvent.isFromSource(8194) && motionEvent.isFromSource(16386) && (toolType == 2 || toolType == 4)) {
            getPointerIconService().getClass();
        }
        return super.onResolvePointerIcon(motionEvent, i4);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i4) {
        if (this.f873e) {
            w1.i iVar = w1.i.f3639d;
            w1.i iVar2 = i4 != 0 ? i4 != 1 ? null : w1.i.f3640e : iVar;
            if (iVar2 != null) {
                iVar = iVar2;
            }
            setLayoutDirection(iVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        r1 = r2.g(i1.h.f1643e);
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
    
        if (r1 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006e, code lost:
    
        r1 = (o3.e) r1;
        r1 = r2.g(i1.r.f1723u);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
    
        if (r1 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        if (r3 != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        throw new java.lang.ClassCastException();
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onScrollCaptureSearch(android.graphics.Rect r6, android.graphics.Point r7, java.util.function.Consumer r8) {
        /*
            r5 = this;
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 31
            if (r6 < r7) goto La2
            c1.y1 r6 = r5.F0
            if (r6 == 0) goto La2
            i1.o r6 = r5.getSemanticsOwner()
            r5.getCoroutineContext()
            r7 = 16
            h1.b[] r8 = new h1.b[r7]
            i1.m r6 = r6.a()
            x.e r0 = new x.e
            i1.m[] r7 = new i1.m[r7]
            r0.<init>(r7)
            r7 = 0
            java.util.List r6 = r6.i(r7, r7)
        L25:
            int r1 = r0.f3743f
            r0.c(r1, r6)
        L2a:
            int r6 = r0.f3743f
            if (r6 == 0) goto L8e
            int r6 = r6 + (-1)
            java.lang.Object r6 = r0.k(r6)
            i1.m r6 = (i1.m) r6
            boolean r1 = i1.p.e(r6)
            i1.i r2 = r6.f1674d
            i.f0 r2 = r2.f1665d
            if (r1 != 0) goto L2a
            i1.u r1 = i1.r.f1711i
            boolean r1 = r2.c(r1)
            if (r1 == 0) goto L49
            goto L2a
        L49:
            b1.k1 r1 = r6.d()
            if (r1 == 0) goto L87
            m0.c r1 = z0.i0.e(r1)
            w1.h r1 = o1.b.u(r1)
            int r3 = r1.f3635a
            int r4 = r1.f3637c
            if (r3 >= r4) goto L2a
            int r3 = r1.f3636b
            int r1 = r1.f3638d
            if (r3 < r1) goto L64
            goto L2a
        L64:
            i1.u r1 = i1.h.f1643e
            java.lang.Object r1 = r2.g(r1)
            r3 = 0
            if (r1 != 0) goto L6e
            r1 = r3
        L6e:
            o3.e r1 = (o3.e) r1
            i1.u r1 = i1.r.f1723u
            java.lang.Object r1 = r2.g(r1)
            if (r1 != 0) goto L79
            goto L7a
        L79:
            r3 = r1
        L7a:
            if (r3 != 0) goto L81
            java.util.List r6 = r6.i(r7, r7)
            goto L25
        L81:
            java.lang.ClassCastException r6 = new java.lang.ClassCastException
            r6.<init>()
            throw r6
        L87:
            java.lang.String r6 = "Expected semantics node to have a coordinator."
            d3.d r6 = b1.c.d(r6)
            throw r6
        L8e:
            r6 = 2
            o3.c[] r6 = new o3.c[r6]
            h1.a r0 = h1.a.f1368f
            r6[r7] = r0
            h1.a r0 = h1.a.f1369g
            r1 = 1
            r6[r1] = r0
            g3.a r0 = new g3.a
            r0.<init>(r7, r6)
            e3.l.X(r8, r0, r7, r7)
        La2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.w.onScrollCaptureSearch(android.graphics.Rect, android.graphics.Point, java.util.function.Consumer):void");
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        j0.c cVar = this.f909w;
        cVar.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (p3.g.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a.a.p(cVar, longSparseArray);
        } else {
            cVar.f1771d.post(new b.b(1, cVar, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z4) {
        boolean zL;
        this.f889m.f960a.setValue(Boolean.valueOf(z4));
        this.E0 = true;
        super.onWindowFocusChanged(z4);
        if (!z4 || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zL = k0.l())) {
            return;
        }
        setShowLayoutBounds(zL);
        m(getRoot());
    }

    public final boolean p(MotionEvent motionEvent) {
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        return 0.0f <= x4 && x4 <= ((float) getWidth()) && 0.0f <= y4 && y4 <= ((float) getHeight());
    }

    public final boolean q(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.f904t0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    public final long r(long j4) {
        z();
        long jI = n0.v.i(this.T, j4);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.f868a0 >> 32)) + Float.intBitsToFloat((int) (jI >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.f868a0 & 4294967295L)) + Float.intBitsToFloat((int) (jI & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i4, Rect rect) {
        if (isFocused()) {
            return true;
        }
        int iOrdinal = ((l0.h) getFocusOwner()).f1892c.a0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return super.requestFocus(i4, rect);
        }
        if (iOrdinal != 3) {
            throw new d3.d();
        }
        l0.b bVarA = l0.d.A(i4);
        int i5 = bVarA != null ? bVarA.f1882a : 7;
        return p3.g.a(((l0.h) getFocusOwner()).e(i5, rect != null ? n0.v.o(rect) : null, new q(i5)), Boolean.TRUE);
    }

    public final void s(boolean z4) {
        t tVar;
        b1.y0 y0Var = this.Q;
        if (y0Var.f564b.s() || ((x.e) y0Var.f567e.f334e).f3743f != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z4) {
                try {
                    tVar = this.C0;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                tVar = null;
            }
            if (y0Var.h(tVar)) {
                requestLayout();
            }
            y0Var.a(false);
            Trace.endSection();
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j4) {
        this.f907v.f689h = j4;
    }

    public final void setConfigurationChangeObserver(o3.c cVar) {
        this.F = cVar;
    }

    public final void setContentCaptureManager$ui_release(j0.c cVar) {
        this.f909w = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [x.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [x.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public void setCoroutineContext(h3.i iVar) {
        this.f885k = iVar;
        h0.l lVar = getRoot().F.f381f;
        if (lVar instanceof v0.q) {
            ((v0.q) lVar).Z();
        }
        if (!lVar.f1354d.f1367q) {
            y0.a.b("visitSubtreeIf called on an unattached node");
        }
        x.e eVar = new x.e(new h0.l[16]);
        h0.l lVar2 = lVar.f1354d;
        h0.l lVar3 = lVar2.f1359i;
        if (lVar3 == null) {
            b1.l.b(eVar, lVar2);
        } else {
            eVar.b(lVar3);
        }
        while (true) {
            int i4 = eVar.f3743f;
            if (i4 == 0) {
                return;
            }
            h0.l lVar4 = (h0.l) eVar.k(i4 - 1);
            if ((lVar4.f1357g & 16) != 0) {
                for (h0.l lVar5 = lVar4; lVar5 != null; lVar5 = lVar5.f1359i) {
                    if ((lVar5.f1356f & 16) != 0) {
                        ?? E = lVar5;
                        ?? eVar2 = 0;
                        while (E != 0) {
                            if (E instanceof b1.v1) {
                                b1.v1 v1Var = (b1.v1) E;
                                if (v1Var instanceof v0.q) {
                                    ((v0.q) v1Var).Z();
                                }
                            } else if ((E.f1356f & 16) != 0 && (E instanceof b1.k)) {
                                int i5 = 0;
                                h0.l lVar6 = null;
                                E = E;
                                eVar2 = eVar2;
                                while (lVar6 != null) {
                                    if ((lVar6.f1356f & 16) != 0) {
                                        i5++;
                                        eVar2 = eVar2;
                                        if (i5 == 1) {
                                            E = lVar6;
                                        } else {
                                            if (eVar2 == 0) {
                                                eVar2 = new x.e(new h0.l[16]);
                                            }
                                            if (E != 0) {
                                                eVar2.b(E);
                                                E = 0;
                                            }
                                            eVar2.b(lVar6);
                                        }
                                    }
                                    lVar6 = lVar6.f1359i;
                                    E = E;
                                    eVar2 = eVar2;
                                }
                                if (i5 == 1) {
                                }
                            }
                            E = b1.l.e(eVar2);
                        }
                    }
                }
            }
            b1.l.b(eVar, lVar4);
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j4) {
        this.V = j4;
    }

    public final void setOnViewTreeOwnersAvailable(o3.c cVar) {
        p viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            cVar.h(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f872d0 = cVar;
    }

    public void setShowLayoutBounds(boolean z4) {
        this.M = z4;
    }

    public void setUncaughtExceptionHandler(b1.w1 w1Var) {
        this.Q.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(b1.q1 q1Var, boolean z4) {
        ArrayList arrayList = this.A;
        if (!z4) {
            if (this.C) {
                return;
            }
            arrayList.remove(q1Var);
            ArrayList arrayList2 = this.B;
            if (arrayList2 != null) {
                arrayList2.remove(q1Var);
                return;
            }
            return;
        }
        if (!this.C) {
            arrayList.add(q1Var);
            return;
        }
        ArrayList arrayList3 = this.B;
        if (arrayList3 == null) {
            arrayList3 = new ArrayList();
            this.B = arrayList3;
        }
        arrayList3.add(q1Var);
    }

    public final void u() {
        i0.c cVar;
        if (this.I) {
            f0.z zVar = getSnapshotObserver().f519a;
            synchronized (zVar.f1246g) {
                try {
                    x.e eVar = zVar.f1245f;
                    int i4 = eVar.f3743f;
                    int i5 = 0;
                    for (int i6 = 0; i6 < i4; i6++) {
                        f0.y yVar = (f0.y) eVar.f3741d[i6];
                        yVar.d();
                        if (!(yVar.f1233f.f1503e != 0)) {
                            i5++;
                        } else if (i5 > 0) {
                            Object[] objArr = eVar.f3741d;
                            objArr[i6 - i5] = objArr[i6];
                        }
                    }
                    int i7 = i4 - i5;
                    e3.l.T(eVar.f3741d, i7, i4);
                    eVar.f3743f = i7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.I = false;
        }
        b1 b1Var = this.N;
        if (b1Var != null) {
            h(b1Var);
        }
        if (g() && (cVar = this.H) != null) {
            i.w wVar = cVar.f1620g;
            if (wVar.f1593d == 0 && cVar.f1621h) {
                ((AutofillManager) cVar.f1614a.f37e).commit();
                cVar.f1621h = false;
            }
            if (wVar.f1593d != 0) {
                cVar.f1621h = true;
            }
        }
        while (this.w0.h() && this.w0.e(0) != null) {
            int i8 = this.w0.f1471b;
            for (int i9 = 0; i9 < i8; i9++) {
                o3.a aVar = (o3.a) this.w0.e(i9);
                i.b0 b0Var = this.w0;
                if (i9 < 0 || i9 >= b0Var.f1471b) {
                    b0Var.m(i9);
                    throw null;
                }
                Object[] objArr2 = b0Var.f1470a;
                Object obj = objArr2[i9];
                objArr2[i9] = null;
                if (aVar != null) {
                    aVar.a();
                }
            }
            this.w0.k(0, i8);
        }
    }

    public final void v(b1.k0 k0Var) {
        d0 d0Var = this.f907v;
        d0Var.f705x = true;
        if (d0Var.m()) {
            d0Var.n(k0Var);
        }
        j0.c cVar = this.f909w;
        cVar.f1777j = true;
        if (cVar.h()) {
            cVar.f1778k.l(d3.n.f1059a);
        }
    }

    public final void w(b1.k0 k0Var, boolean z4, boolean z5) {
        b1.k0 k0VarR;
        b1.k0 k0VarR2;
        b1.y0 y0Var = this.Q;
        if (!z4) {
            if (y0Var.m(k0Var, z5)) {
                C(k0Var);
                return;
            }
            return;
        }
        b1.m mVar = y0Var.f564b;
        b1.k0 k0Var2 = k0Var.f411j;
        b1.n0 n0Var = k0Var.G;
        if (k0Var2 == null) {
            y0.a.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = n0Var.f457d.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw new d3.d();
                }
                if (!n0Var.f458e || z5) {
                    n0Var.f458e = true;
                    n0Var.f469p.f320t = true;
                    if (k0Var.O) {
                        return;
                    }
                    if ((p3.g.a(k0Var.H(), Boolean.TRUE) || b1.y0.f(k0Var)) && ((k0VarR = k0Var.r()) == null || !k0VarR.G.f458e)) {
                        mVar.k(k0Var, b1.u.f527d);
                    } else if ((k0Var.G() || b1.y0.g(k0Var)) && ((k0VarR2 = k0Var.r()) == null || !k0VarR2.o())) {
                        mVar.k(k0Var, b1.u.f529f);
                    }
                    if (y0Var.f566d) {
                        return;
                    }
                    C(k0Var);
                    return;
                }
                return;
            }
        }
        y0Var.f570h.b(new b1.x0(k0Var, true, z5));
    }

    public final void x(b1.k0 k0Var, boolean z4, boolean z5) {
        b1.n0 n0Var = k0Var.G;
        b1.u uVar = b1.u.f530g;
        b1.y0 y0Var = this.Q;
        if (!z4) {
            y0Var.getClass();
            int iOrdinal = n0Var.f457d.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                throw new d3.d();
            }
            b1.k0 k0VarR = k0Var.r();
            boolean z6 = k0VarR == null || k0VarR.G();
            if (!z5) {
                if (k0Var.o()) {
                    return;
                }
                if (k0Var.n() && k0Var.G() == z6 && k0Var.G() == n0Var.f469p.f319s) {
                    return;
                }
            }
            b1.a1 a1Var = n0Var.f469p;
            a1Var.f321u = true;
            a1Var.f322v = true;
            if (!k0Var.O && a1Var.f319s && z6) {
                if ((k0VarR == null || !k0VarR.n()) && (k0VarR == null || !k0VarR.o())) {
                    y0Var.f564b.k(k0Var, uVar);
                }
                if (y0Var.f566d) {
                    return;
                }
                C(null);
                return;
            }
            return;
        }
        b1.m mVar = y0Var.f564b;
        int iOrdinal2 = n0Var.f457d.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    throw new d3.d();
                }
            }
        }
        if ((n0Var.f458e || n0Var.f459f) && !z5) {
            return;
        }
        n0Var.f459f = true;
        n0Var.f460g = true;
        b1.a1 a1Var2 = n0Var.f469p;
        a1Var2.f321u = true;
        a1Var2.f322v = true;
        if (k0Var.O) {
            return;
        }
        b1.k0 k0VarR2 = k0Var.r();
        if (p3.g.a(k0Var.H(), Boolean.TRUE) && ((k0VarR2 == null || !k0VarR2.G.f458e) && (k0VarR2 == null || !k0VarR2.G.f459f))) {
            mVar.k(k0Var, b1.u.f528e);
        } else if (k0Var.G() && ((k0VarR2 == null || !k0VarR2.n()) && (k0VarR2 == null || !k0VarR2.o()))) {
            mVar.k(k0Var, uVar);
        }
        if (y0Var.f566d) {
            return;
        }
        C(null);
    }

    public final void y() {
        d0 d0Var = this.f907v;
        d0Var.f705x = true;
        if (d0Var.m() && !d0Var.I) {
            d0Var.I = true;
            d0Var.f693l.post(d0Var.K);
        }
        j0.c cVar = this.f909w;
        cVar.f1777j = true;
        if (!cVar.h() || cVar.f1784q) {
            return;
        }
        cVar.f1784q = true;
        cVar.f1779l.post(cVar.f1785r);
    }

    public final void z() {
        if (this.W) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.V) {
            this.V = jCurrentAnimationTimeMillis;
            f1 f1Var = this.D0;
            float[] fArr = this.T;
            f1Var.e(this, fArr);
            k0.n(fArr, this.U);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            int[] iArr = this.S;
            view.getLocationOnScreen(iArr);
            float f4 = iArr[0];
            float f5 = iArr[1];
            view.getLocationInWindow(iArr);
            float f6 = iArr[0];
            float f7 = f5 - iArr[1];
            this.f868a0 = (Float.floatToRawIntBits(f4 - f6) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4) {
        p3.g.b(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i4, layoutParams, true);
    }

    public h getAccessibilityManager() {
        return this.f910x;
    }

    public i getClipboard() {
        return this.K;
    }

    public j getClipboardManager() {
        return this.J;
    }

    /* renamed from: getDragAndDropManager, reason: merged with bridge method [inline-methods] */
    public k0.a m3getDragAndDropManager() {
        return this.f887l;
    }

    public i.v getLayoutNodes() {
        return this.f899r;
    }

    public w getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, int i5) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i4;
        layoutParamsGenerateDefaultLayoutParams.height = i5;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i4, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i4, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @d3.a
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @d3.a
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui_release(b1.w1 w1Var) {
    }
}
