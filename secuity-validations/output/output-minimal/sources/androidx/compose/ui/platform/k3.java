package androidx.compose.ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import androidx.lifecycle.k;
import c4.k1;
import f4.b0;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class k3 {

    /* renamed from: a, reason: collision with root package name */
    private static final Map f656a = new LinkedHashMap();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements androidx.lifecycle.m {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ c4.g0 f659m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v.i2 f660n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ v.f3 f661o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ v3.z f662p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ View f663q;

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f664a;

            static {
                int[] iArr = new int[k.a.values().length];
                try {
                    iArr[k.a.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[k.a.ON_START.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[k.a.ON_STOP.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[k.a.ON_DESTROY.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[k.a.ON_PAUSE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[k.a.ON_RESUME.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[k.a.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                f664a = iArr;
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        /* renamed from: androidx.compose.ui.platform.k3$b$b, reason: collision with other inner class name */
        static final class C0009b extends o3.l implements u3.p {

            /* renamed from: q, reason: collision with root package name */
            int f665q;

            /* renamed from: r, reason: collision with root package name */
            private /* synthetic */ Object f666r;

            /* renamed from: s, reason: collision with root package name */
            final /* synthetic */ v3.z f667s;

            /* renamed from: t, reason: collision with root package name */
            final /* synthetic */ v.f3 f668t;

            /* renamed from: u, reason: collision with root package name */
            final /* synthetic */ androidx.lifecycle.o f669u;

            /* renamed from: v, reason: collision with root package name */
            final /* synthetic */ b f670v;

            /* renamed from: w, reason: collision with root package name */
            final /* synthetic */ View f671w;

            /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
            /* renamed from: androidx.compose.ui.platform.k3$b$b$a */
            static final class a extends o3.l implements u3.p {

                /* renamed from: q, reason: collision with root package name */
                int f672q;

                /* renamed from: r, reason: collision with root package name */
                final /* synthetic */ f4.f0 f673r;

                /* renamed from: s, reason: collision with root package name */
                final /* synthetic */ m2 f674s;

                /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
                /* renamed from: androidx.compose.ui.platform.k3$b$b$a$a, reason: collision with other inner class name */
                static final class C0010a implements f4.d {

                    /* renamed from: m, reason: collision with root package name */
                    final /* synthetic */ m2 f675m;

                    C0010a(m2 m2Var) {
                        this.f675m = m2Var;
                    }

                    public final Object a(float f5, m3.d dVar) {
                        this.f675m.d(f5);
                        return i3.x.f2830a;
                    }

                    @Override // f4.d
                    public /* bridge */ /* synthetic */ Object l(Object obj, m3.d dVar) {
                        return a(((Number) obj).floatValue(), dVar);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                a(f4.f0 f0Var, m2 m2Var, m3.d dVar) {
                    super(2, dVar);
                    this.f673r = f0Var;
                    this.f674s = m2Var;
                }

                @Override // o3.a
                public final m3.d o(Object obj, m3.d dVar) {
                    return new a(this.f673r, this.f674s, dVar);
                }

                @Override // o3.a
                public final Object r(Object obj) {
                    Object objE = n3.b.e();
                    int i5 = this.f672q;
                    if (i5 == 0) {
                        i3.q.b(obj);
                        f4.f0 f0Var = this.f673r;
                        C0010a c0010a = new C0010a(this.f674s);
                        this.f672q = 1;
                        if (f0Var.a(c0010a, this) == objE) {
                            return objE;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i3.q.b(obj);
                    }
                    throw new i3.f();
                }

                @Override // u3.p
                /* renamed from: u, reason: merged with bridge method [inline-methods] */
                public final Object f(c4.g0 g0Var, m3.d dVar) {
                    return ((a) o(g0Var, dVar)).r(i3.x.f2830a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0009b(v3.z zVar, v.f3 f3Var, androidx.lifecycle.o oVar, b bVar, View view, m3.d dVar) {
                super(2, dVar);
                this.f667s = zVar;
                this.f668t = f3Var;
                this.f669u = oVar;
                this.f670v = bVar;
                this.f671w = view;
            }

            @Override // o3.a
            public final m3.d o(Object obj, m3.d dVar) {
                C0009b c0009b = new C0009b(this.f667s, this.f668t, this.f669u, this.f670v, this.f671w, dVar);
                c0009b.f666r = obj;
                return c0009b;
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [int] */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v12, types: [c4.k1] */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v16 */
            @Override // o3.a
            public final Object r(Object obj) throws Throwable {
                Throwable th;
                c4.k1 k1Var;
                c4.k1 k1VarB;
                Object objE = n3.b.e();
                ?? r12 = this.f665q;
                try {
                    if (r12 == 0) {
                        i3.q.b(obj);
                        c4.g0 g0Var = (c4.g0) this.f666r;
                        try {
                            m2 m2Var = (m2) this.f667s.f5627m;
                            if (m2Var != null) {
                                f4.f0 f0VarE = k3.e(this.f671w.getContext().getApplicationContext());
                                m2Var.d(((Number) f0VarE.getValue()).floatValue());
                                k1VarB = c4.i.b(g0Var, null, null, new a(f0VarE, m2Var, null), 3, null);
                            } else {
                                k1VarB = null;
                            }
                            v.f3 f3Var = this.f668t;
                            this.f666r = k1VarB;
                            this.f665q = 1;
                            r12 = k1VarB;
                            if (f3Var.N0(this) == objE) {
                                return objE;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            k1Var = null;
                            if (k1Var != null) {
                                k1.a.a(k1Var, null, 1, null);
                            }
                            this.f669u.f().c(this.f670v);
                            throw th;
                        }
                    } else {
                        if (r12 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c4.k1 k1Var2 = (c4.k1) this.f666r;
                        i3.q.b(obj);
                        r12 = k1Var2;
                    }
                    if (r12 != 0) {
                        k1.a.a(r12, null, 1, null);
                    }
                    this.f669u.f().c(this.f670v);
                    return i3.x.f2830a;
                } catch (Throwable th3) {
                    th = th3;
                    k1Var = r12;
                }
            }

            @Override // u3.p
            /* renamed from: u, reason: merged with bridge method [inline-methods] */
            public final Object f(c4.g0 g0Var, m3.d dVar) {
                return ((C0009b) o(g0Var, dVar)).r(i3.x.f2830a);
            }
        }

        b(c4.g0 g0Var, v.i2 i2Var, v.f3 f3Var, v3.z zVar, View view) {
            this.f659m = g0Var;
            this.f660n = i2Var;
            this.f661o = f3Var;
            this.f662p = zVar;
            this.f663q = view;
        }

        @Override // androidx.lifecycle.m
        public void n(androidx.lifecycle.o oVar, k.a aVar) {
            switch (a.f664a[aVar.ordinal()]) {
                case 1:
                    c4.i.b(this.f659m, null, c4.i0.f1436p, new C0009b(this.f662p, this.f661o, oVar, this, this.f663q, null), 1, null);
                    return;
                case 2:
                    v.i2 i2Var = this.f660n;
                    if (i2Var != null) {
                        i2Var.g();
                    }
                    this.f661o.M0();
                    return;
                case 3:
                    this.f661o.w0();
                    return;
                case 4:
                    this.f661o.g0();
                    return;
                case 5:
                case 6:
                case 7:
                    return;
                default:
                    throw new i3.l();
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        Object f676q;

        /* renamed from: r, reason: collision with root package name */
        int f677r;

        /* renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f678s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ ContentResolver f679t;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ Uri f680u;

        /* renamed from: v, reason: collision with root package name */
        final /* synthetic */ d f681v;

        /* renamed from: w, reason: collision with root package name */
        final /* synthetic */ e4.g f682w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ Context f683x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ContentResolver contentResolver, Uri uri, d dVar, e4.g gVar, Context context, m3.d dVar2) {
            super(2, dVar2);
            this.f679t = contentResolver;
            this.f680u = uri;
            this.f681v = dVar;
            this.f682w = gVar;
            this.f683x = context;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            c cVar = new c(this.f679t, this.f680u, this.f681v, this.f682w, this.f683x, dVar);
            cVar.f678s = obj;
            return cVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
        
            if (r4.l(r9, r8) == r0) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[Catch: all -> 0x001b, TRY_LEAVE, TryCatch #0 {all -> 0x001b, blocks: (B:7:0x0016, B:18:0x0048, B:22:0x0058, B:24:0x0060, B:14:0x002d, B:17:0x0042), top: B:31:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:8:0x0019). Please report as a decompilation issue!!! */
        @Override // o3.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object r(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = n3.b.e()
                int r1 = r8.f677r
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L31
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                java.lang.Object r1 = r8.f676q
                e4.i r1 = (e4.i) r1
                java.lang.Object r4 = r8.f678s
                f4.d r4 = (f4.d) r4
                i3.q.b(r9)     // Catch: java.lang.Throwable -> L1b
            L19:
                r9 = r4
                goto L48
            L1b:
                r9 = move-exception
                goto L8c
            L1d:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L25:
                java.lang.Object r1 = r8.f676q
                e4.i r1 = (e4.i) r1
                java.lang.Object r4 = r8.f678s
                f4.d r4 = (f4.d) r4
                i3.q.b(r9)     // Catch: java.lang.Throwable -> L1b
                goto L58
            L31:
                i3.q.b(r9)
                java.lang.Object r9 = r8.f678s
                f4.d r9 = (f4.d) r9
                android.content.ContentResolver r1 = r8.f679t
                android.net.Uri r4 = r8.f680u
                r5 = 0
                androidx.compose.ui.platform.k3$d r6 = r8.f681v
                r1.registerContentObserver(r4, r5, r6)
                e4.g r1 = r8.f682w     // Catch: java.lang.Throwable -> L1b
                e4.i r1 = r1.iterator()     // Catch: java.lang.Throwable -> L1b
            L48:
                r8.f678s = r9     // Catch: java.lang.Throwable -> L1b
                r8.f676q = r1     // Catch: java.lang.Throwable -> L1b
                r8.f677r = r3     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r4 = r1.a(r8)     // Catch: java.lang.Throwable -> L1b
                if (r4 != r0) goto L55
                goto L81
            L55:
                r7 = r4
                r4 = r9
                r9 = r7
            L58:
                java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L1b
                boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L1b
                if (r9 == 0) goto L82
                r1.next()     // Catch: java.lang.Throwable -> L1b
                android.content.Context r9 = r8.f683x     // Catch: java.lang.Throwable -> L1b
                android.content.ContentResolver r9 = r9.getContentResolver()     // Catch: java.lang.Throwable -> L1b
                java.lang.String r5 = "animator_duration_scale"
                r6 = 1065353216(0x3f800000, float:1.0)
                float r9 = android.provider.Settings.Global.getFloat(r9, r5, r6)     // Catch: java.lang.Throwable -> L1b
                java.lang.Float r9 = o3.b.b(r9)     // Catch: java.lang.Throwable -> L1b
                r8.f678s = r4     // Catch: java.lang.Throwable -> L1b
                r8.f676q = r1     // Catch: java.lang.Throwable -> L1b
                r8.f677r = r2     // Catch: java.lang.Throwable -> L1b
                java.lang.Object r9 = r4.l(r9, r8)     // Catch: java.lang.Throwable -> L1b
                if (r9 != r0) goto L19
            L81:
                return r0
            L82:
                android.content.ContentResolver r9 = r8.f679t
                androidx.compose.ui.platform.k3$d r0 = r8.f681v
                r9.unregisterContentObserver(r0)
                i3.x r9 = i3.x.f2830a
                return r9
            L8c:
                android.content.ContentResolver r0 = r8.f679t
                androidx.compose.ui.platform.k3$d r1 = r8.f681v
                r0.unregisterContentObserver(r1)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.k3.c.r(java.lang.Object):java.lang.Object");
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(f4.d dVar, m3.d dVar2) {
            return ((c) o(dVar, dVar2)).r(i3.x.f2830a);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d extends ContentObserver {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ e4.g f684a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e4.g gVar, Handler handler) {
            super(handler);
            this.f684a = gVar;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z4, Uri uri) {
            this.f684a.u(i3.x.f2830a);
        }
    }

    public static final v.f3 b(View view, m3.g gVar, androidx.lifecycle.k kVar) {
        v.i2 i2Var;
        if (gVar.a(m3.e.f3537i) == null || gVar.a(v.n1.f5395l) == null) {
            gVar = q0.f810y.a().t(gVar);
        }
        v.n1 n1Var = (v.n1) gVar.a(v.n1.f5395l);
        if (n1Var != null) {
            v.i2 i2Var2 = new v.i2(n1Var);
            i2Var2.d();
            i2Var = i2Var2;
        } else {
            i2Var = null;
        }
        v3.z zVar = new v3.z();
        m3.g m2Var = (i0.m) gVar.a(i0.m.f2765g);
        if (m2Var == null) {
            m2Var = new m2();
            zVar.f5627m = m2Var;
        }
        m3.g gVarT = gVar.t(i2Var != null ? i2Var : m3.h.f3540m).t(m2Var);
        v.f3 f3Var = new v.f3(gVarT);
        f3Var.w0();
        c4.g0 g0VarA = c4.h0.a(gVarT);
        if (kVar == null) {
            androidx.lifecycle.o oVarA = androidx.lifecycle.o0.a(view);
            kVar = oVarA != null ? oVarA.f() : null;
        }
        if (kVar != null) {
            view.addOnAttachStateChangeListener(new a(view, f3Var));
            kVar.a(new b(g0VarA, i2Var, f3Var, zVar, view));
            return f3Var;
        }
        a1.a.c("ViewTreeLifecycleOwner not found from " + view);
        throw new i3.f();
    }

    public static /* synthetic */ v.f3 c(View view, m3.g gVar, androidx.lifecycle.k kVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            gVar = m3.h.f3540m;
        }
        if ((i5 & 2) != 0) {
            kVar = null;
        }
        return b(view, gVar, kVar);
    }

    public static final v.x d(View view) {
        v.x xVarF = f(view);
        if (xVarF != null) {
            return xVarF;
        }
        Object parent = view.getParent();
        while (xVarF == null && (parent instanceof View)) {
            View view2 = (View) parent;
            xVarF = f(view2);
            parent = view2.getParent();
        }
        return xVarF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f4.f0 e(Context context) {
        f4.f0 f0Var;
        Map map = f656a;
        synchronized (map) {
            try {
                Object objN = map.get(context);
                if (objN == null) {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriFor = Settings.Global.getUriFor("animator_duration_scale");
                    e4.g gVarB = e4.j.b(-1, null, null, 6, null);
                    objN = f4.e.n(f4.e.k(new c(contentResolver, uriFor, new d(gVarB, g2.c.a(Looper.getMainLooper())), gVarB, context, null)), c4.h0.b(), b0.a.b(f4.b0.f2158a, 0L, 0L, 3, null), Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
                    map.put(context, objN);
                }
                f0Var = (f4.f0) objN;
            } catch (Throwable th) {
                throw th;
            }
        }
        return f0Var;
    }

    public static final v.x f(View view) {
        Object tag = view.getTag(i0.n.G);
        if (tag instanceof v.x) {
            return (v.x) tag;
        }
        return null;
    }

    private static final View g(View view) {
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            if (view2.getId() == 16908290) {
                break;
            }
            parent = view2.getParent();
            view = view2;
        }
        return view;
    }

    public static final v.f3 h(View view) {
        if (!view.isAttachedToWindow()) {
            a1.a.b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        View viewG = g(view);
        v.x xVarF = f(viewG);
        if (xVarF == null) {
            return j3.f646a.a(viewG);
        }
        if (xVarF instanceof v.f3) {
            return (v.f3) xVarF;
        }
        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
    }

    public static final void i(View view, v.x xVar) {
        view.setTag(i0.n.G, xVar);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements View.OnAttachStateChangeListener {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ View f657m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v.f3 f658n;

        a(View view, v.f3 f3Var) {
            this.f657m = view;
            this.f658n = f3Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            this.f657m.removeOnAttachStateChangeListener(this);
            this.f658n.g0();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
