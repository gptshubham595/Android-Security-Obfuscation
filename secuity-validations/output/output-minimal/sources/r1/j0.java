package r1;

import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import n1.m2;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j0 implements z {

    /* renamed from: a, reason: collision with root package name */
    private final View f4404a;

    /* renamed from: b, reason: collision with root package name */
    private final s f4405b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f4406c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4407d;

    /* renamed from: e, reason: collision with root package name */
    private u3.l f4408e;

    /* renamed from: f, reason: collision with root package name */
    private u3.l f4409f;

    /* renamed from: g, reason: collision with root package name */
    private g0 f4410g;

    /* renamed from: h, reason: collision with root package name */
    private q f4411h;

    /* renamed from: i, reason: collision with root package name */
    private List f4412i;

    /* renamed from: j, reason: collision with root package name */
    private final i3.g f4413j;

    /* renamed from: k, reason: collision with root package name */
    private final k f4414k;

    /* renamed from: l, reason: collision with root package name */
    private final x.c f4415l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a {

        /* renamed from: m, reason: collision with root package name */
        public static final a f4416m = new a("StartInput", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final a f4417n = new a("StopInput", 1);

        /* renamed from: o, reason: collision with root package name */
        public static final a f4418o = new a("ShowKeyboard", 2);

        /* renamed from: p, reason: collision with root package name */
        public static final a f4419p = new a("HideKeyboard", 3);

        /* renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ a[] f4420q;

        /* renamed from: r, reason: collision with root package name */
        private static final /* synthetic */ p3.a f4421r;

        static {
            a[] aVarArrA = a();
            f4420q = aVarArrA;
            f4421r = p3.b.a(aVarArrA);
        }

        private a(String str, int i5) {
        }

        private static final /* synthetic */ a[] a() {
            return new a[]{f4416m, f4417n, f4418o, f4419p};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f4420q.clone();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.a {
        b() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final BaseInputConnection a() {
            return new BaseInputConnection(j0.this.h(), false);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c implements r {
        c() {
        }

        @Override // r1.r
        public void a(KeyEvent keyEvent) {
            j0.this.g().sendKeyEvent(keyEvent);
        }

        @Override // r1.r
        public void b(a0 a0Var) {
            int size = j0.this.f4412i.size();
            for (int i5 = 0; i5 < size; i5++) {
                if (v3.n.a(((WeakReference) j0.this.f4412i.get(i5)).get(), a0Var)) {
                    j0.this.f4412i.remove(i5);
                    return;
                }
            }
        }

        @Override // r1.r
        public void c(int i5) {
            j0.this.f4409f.i(p.i(i5));
        }

        @Override // r1.r
        public void d(List list) {
            j0.this.f4408e.i(list);
        }

        @Override // r1.r
        public void e(boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
            j0.this.f4414k.a(z4, z5, z6, z7, z8, z9);
        }
    }

    public j0(View view, x0.e eVar, s sVar, Executor executor) {
        this.f4404a = view;
        this.f4405b = sVar;
        this.f4406c = executor;
        this.f4408e = d.f4424n;
        this.f4409f = e.f4425n;
        this.f4410g = new g0("", m2.f3672b.a(), (m2) null, 4, (v3.h) null);
        this.f4411h = q.f4461g.a();
        this.f4412i = new ArrayList();
        this.f4413j = i3.h.a(i3.k.f2813o, new b());
        this.f4414k = new k(eVar, sVar);
        this.f4415l = new x.c(new a[16], 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection g() {
        return (BaseInputConnection) this.f4413j.getValue();
    }

    public final InputConnection f(EditorInfo editorInfo) {
        if (!this.f4407d) {
            return null;
        }
        m0.h(editorInfo, this.f4411h, this.f4410g);
        m0.i(editorInfo);
        a0 a0Var = new a0(this.f4410g, new c(), this.f4411h.b());
        this.f4412i.add(new WeakReference(a0Var));
        return a0Var;
    }

    public final View h() {
        return this.f4404a;
    }

    public final boolean i() {
        return this.f4407d;
    }

    public /* synthetic */ j0(View view, x0.e eVar, s sVar, Executor executor, int i5, v3.h hVar) {
        this(view, eVar, sVar, (i5 & 8) != 0 ? m0.d(Choreographer.getInstance()) : executor);
    }

    public j0(View view, x0.e eVar) {
        this(view, eVar, new t(view), null, 8, null);
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final d f4424n = new d();

        d() {
            super(1);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((List) obj);
            return i3.x.f2830a;
        }

        public final void c(List list) {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class e extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final e f4425n = new e();

        e() {
            super(1);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c(((p) obj).o());
            return i3.x.f2830a;
        }

        public final void c(int i5) {
        }
    }
}
