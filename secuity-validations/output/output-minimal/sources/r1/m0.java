package r1;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import java.util.concurrent.Executor;
import n1.m2;
import r1.p;
import r1.v;
import r1.w;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class m0 {
    public static final Executor d(final Choreographer choreographer) {
        return new Executor() { // from class: r1.k0
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                m0.e(choreographer, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Choreographer choreographer, final Runnable runnable) {
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: r1.l0
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j5) {
                m0.f(runnable, j5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(Runnable runnable, long j5) {
        runnable.run();
    }

    private static final boolean g(int i5, int i6) {
        return (i5 & i6) == i6;
    }

    public static final void h(EditorInfo editorInfo, q qVar, g0 g0Var) {
        int iD = qVar.d();
        p.a aVar = p.f4450b;
        int i5 = 6;
        if (p.l(iD, aVar.a())) {
            if (!qVar.g()) {
                i5 = 0;
            }
        } else if (p.l(iD, aVar.e())) {
            i5 = 1;
        } else if (p.l(iD, aVar.c())) {
            i5 = 2;
        } else if (p.l(iD, aVar.d())) {
            i5 = 5;
        } else if (p.l(iD, aVar.f())) {
            i5 = 7;
        } else if (p.l(iD, aVar.g())) {
            i5 = 3;
        } else if (p.l(iD, aVar.h())) {
            i5 = 4;
        } else if (!p.l(iD, aVar.b())) {
            throw new IllegalStateException("invalid ImeAction");
        }
        editorInfo.imeOptions = i5;
        qVar.f();
        int iE = qVar.e();
        w.a aVar2 = w.f4479a;
        if (w.k(iE, aVar2.h())) {
            editorInfo.inputType = 1;
        } else if (w.k(iE, aVar2.a())) {
            editorInfo.inputType = 1;
            editorInfo.imeOptions |= Integer.MIN_VALUE;
        } else if (w.k(iE, aVar2.d())) {
            editorInfo.inputType = 2;
        } else if (w.k(iE, aVar2.g())) {
            editorInfo.inputType = 3;
        } else if (w.k(iE, aVar2.i())) {
            editorInfo.inputType = 17;
        } else if (w.k(iE, aVar2.c())) {
            editorInfo.inputType = 33;
        } else if (w.k(iE, aVar2.f())) {
            editorInfo.inputType = 129;
        } else if (w.k(iE, aVar2.e())) {
            editorInfo.inputType = 18;
        } else {
            if (!w.k(iE, aVar2.b())) {
                throw new IllegalStateException("Invalid Keyboard Type");
            }
            editorInfo.inputType = 8194;
        }
        if (!qVar.g() && g(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            if (p.l(qVar.d(), aVar.a())) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (g(editorInfo.inputType, 1)) {
            int iC = qVar.c();
            v.a aVar3 = v.f4473a;
            if (v.f(iC, aVar3.a())) {
                editorInfo.inputType |= 4096;
            } else if (v.f(iC, aVar3.d())) {
                editorInfo.inputType |= 8192;
            } else if (v.f(iC, aVar3.c())) {
                editorInfo.inputType |= 16384;
            }
            if (qVar.b()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = m2.k(g0Var.g());
        editorInfo.initialSelEnd = m2.g(g0Var.g());
        m2.a.d(editorInfo, g0Var.h());
        editorInfo.imeOptions |= 33554432;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(EditorInfo editorInfo) {
        if (androidx.emoji2.text.f.g()) {
            androidx.emoji2.text.f.c().p(editorInfo);
        }
    }
}
