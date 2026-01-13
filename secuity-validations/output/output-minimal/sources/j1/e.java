package j1;

import android.os.CancellationSignal;
import c4.g0;
import c4.k1;
import i3.x;
import u3.p;
import v3.o;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e {

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ CancellationSignal f2925n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CancellationSignal cancellationSignal) {
            super(1);
            this.f2925n = cancellationSignal;
        }

        public final void c(Throwable th) {
            if (th != null) {
                this.f2925n.cancel();
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((Throwable) obj);
            return x.f2830a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final k1 c(g0 g0Var, CancellationSignal cancellationSignal, p pVar) {
        final k1 k1VarB = c4.i.b(g0Var, null, null, pVar, 3, null);
        k1VarB.f(new a(cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: j1.d
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                e.d(k1VarB);
            }
        });
        return k1VarB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(k1 k1Var) {
        k1.a.a(k1Var, null, 1, null);
    }
}
