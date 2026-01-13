package c1;

import android.os.Looper;
import android.view.Choreographer;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l0 extends p3.h implements o3.a {
    public static final l0 A;
    public static final l0 B;
    public static final l0 C;
    public static final l0 D;
    public static final l0 E;
    public static final l0 F;
    public static final l0 G;
    public static final l0 H;

    /* renamed from: f, reason: collision with root package name */
    public static final l0 f732f;

    /* renamed from: g, reason: collision with root package name */
    public static final l0 f733g;

    /* renamed from: h, reason: collision with root package name */
    public static final l0 f734h;

    /* renamed from: i, reason: collision with root package name */
    public static final l0 f735i;

    /* renamed from: j, reason: collision with root package name */
    public static final l0 f736j;

    /* renamed from: k, reason: collision with root package name */
    public static final l0 f737k;

    /* renamed from: l, reason: collision with root package name */
    public static final l0 f738l;

    /* renamed from: m, reason: collision with root package name */
    public static final l0 f739m;

    /* renamed from: n, reason: collision with root package name */
    public static final l0 f740n;

    /* renamed from: o, reason: collision with root package name */
    public static final l0 f741o;

    /* renamed from: p, reason: collision with root package name */
    public static final l0 f742p;

    /* renamed from: q, reason: collision with root package name */
    public static final l0 f743q;

    /* renamed from: r, reason: collision with root package name */
    public static final l0 f744r;

    /* renamed from: s, reason: collision with root package name */
    public static final l0 f745s;

    /* renamed from: t, reason: collision with root package name */
    public static final l0 f746t;

    /* renamed from: u, reason: collision with root package name */
    public static final l0 f747u;

    /* renamed from: v, reason: collision with root package name */
    public static final l0 f748v;

    /* renamed from: w, reason: collision with root package name */
    public static final l0 f749w;

    /* renamed from: x, reason: collision with root package name */
    public static final l0 f750x;

    /* renamed from: y, reason: collision with root package name */
    public static final l0 f751y;

    /* renamed from: z, reason: collision with root package name */
    public static final l0 f752z;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f753e;

    static {
        int i4 = 0;
        f732f = new l0(i4, 0);
        f733g = new l0(i4, 1);
        f734h = new l0(i4, 2);
        f735i = new l0(i4, 3);
        f736j = new l0(i4, 4);
        f737k = new l0(i4, 5);
        f738l = new l0(i4, 6);
        f739m = new l0(i4, 7);
        f740n = new l0(i4, 8);
        f741o = new l0(i4, 9);
        f742p = new l0(i4, 10);
        f743q = new l0(i4, 11);
        f744r = new l0(i4, 12);
        f745s = new l0(i4, 13);
        f746t = new l0(i4, 14);
        f747u = new l0(i4, 15);
        f748v = new l0(i4, 16);
        f749w = new l0(i4, 17);
        f750x = new l0(i4, 18);
        f751y = new l0(i4, 19);
        f752z = new l0(i4, 20);
        A = new l0(i4, 21);
        B = new l0(i4, 22);
        C = new l0(i4, 23);
        D = new l0(i4, 24);
        E = new l0(i4, 25);
        F = new l0(i4, 26);
        G = new l0(i4, 27);
        H = new l0(i4, 28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(int i4, int i5) {
        super(i4);
        this.f753e = i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o3.a
    public final Object a() throws Throwable {
        w3.h0 h0VarA;
        h3.i iVarD;
        Choreographer choreographer;
        Object[] objArr = 0;
        switch (this.f753e) {
            case 0:
                s0.b("LocalConfiguration");
                throw null;
            case 1:
                s0.b("LocalContext");
                throw null;
            case 2:
                s0.b("LocalImageVectorCache");
                throw null;
            case 3:
                s0.b("LocalResourceIdCache");
                throw null;
            case 4:
                s0.b("LocalView");
                throw null;
            case 5:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    d4.e eVar = w3.a0.f3649a;
                    x3.c cVar = b4.o.f628a;
                    o3.e t0Var = new t0(2, objArr == true ? 1 : 0, 0);
                    Thread threadCurrentThread = Thread.currentThread();
                    h3.e eVar2 = h3.e.f1456d;
                    h3.f fVar = (h3.f) cVar.c(eVar2);
                    h3.j jVar = h3.j.f1457d;
                    if (fVar == null) {
                        h0VarA = w3.d1.a();
                        iVarD = w3.u.d(jVar, r3.a.G(cVar, h0VarA), true);
                        d4.e eVar3 = w3.a0.f3649a;
                        if (iVarD != eVar3 && iVarD.c(eVar2) == null) {
                            iVarD = iVarD.t(eVar3);
                        }
                    } else {
                        if (fVar instanceof w3.h0) {
                        }
                        h0VarA = (w3.h0) w3.d1.f3657a.get();
                        iVarD = w3.u.d(jVar, cVar, true);
                        d4.e eVar4 = w3.a0.f3649a;
                        if (iVarD != eVar4 && iVarD.c(eVar2) == null) {
                            iVarD = iVarD.t(eVar4);
                        }
                    }
                    w3.c cVar2 = new w3.c(iVarD, threadCurrentThread, h0VarA);
                    cVar2.a0(w3.t.f3706d, cVar2, t0Var);
                    w3.h0 h0Var = cVar2.f3652h;
                    if (h0Var != null) {
                        int i4 = w3.h0.f3674i;
                        h0Var.v(false);
                    }
                    while (!Thread.interrupted()) {
                        try {
                            long jW = h0Var != null ? h0Var.w() : Long.MAX_VALUE;
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w3.u0.f3725d;
                            if (atomicReferenceFieldUpdater.get(cVar2) instanceof w3.k0) {
                                LockSupport.parkNanos(cVar2, jW);
                            } else {
                                if (h0Var != null) {
                                    int i5 = w3.h0.f3674i;
                                    h0Var.m(false);
                                }
                                Object objM = w3.u.m(atomicReferenceFieldUpdater.get(cVar2));
                                w3.m mVar = objM instanceof w3.m ? (w3.m) objM : null;
                                if (mVar != null) {
                                    throw mVar.f3690a;
                                }
                                choreographer = (Choreographer) objM;
                            }
                        } catch (Throwable th) {
                            if (h0Var != null) {
                                int i6 = w3.h0.f3674i;
                                h0Var.m(false);
                            }
                            throw th;
                        }
                    }
                    InterruptedException interruptedException = new InterruptedException();
                    cVar2.w(interruptedException);
                    throw interruptedException;
                }
                w0 w0Var = new w0(choreographer, a.a.o(Looper.getMainLooper()));
                return r3.a.G(w0Var, w0Var.f927o);
            case 6:
            case 7:
                return null;
            case 8:
                m1.b("LocalAutofillManager");
                throw null;
            case 9:
                m1.b("LocalAutofillTree");
                throw null;
            case 10:
                m1.b("LocalClipboard");
                throw null;
            case 11:
                m1.b("LocalClipboardManager");
                throw null;
            case 12:
                return Boolean.TRUE;
            case 13:
                m1.b("LocalDensity");
                throw null;
            case 14:
                m1.b("LocalFocusManager");
                throw null;
            case 15:
                m1.b("LocalFontFamilyResolver");
                throw null;
            case 16:
                m1.b("LocalFontLoader");
                throw null;
            case 17:
                m1.b("LocalGraphicsContext");
                throw null;
            case 18:
                m1.b("LocalHapticFeedback");
                throw null;
            case 19:
                m1.b("LocalInputManager");
                throw null;
            case 20:
                m1.b("LocalLayoutDirection");
                throw null;
            case 21:
                return null;
            case 22:
                return Boolean.FALSE;
            case 23:
            case 24:
                return null;
            case 25:
                m1.b("LocalTextToolbar");
                throw null;
            case 26:
                m1.b("LocalUriHandler");
                throw null;
            case 27:
                m1.b("LocalViewConfiguration");
                throw null;
            default:
                m1.b("LocalWindowInfo");
                throw null;
        }
    }
}
