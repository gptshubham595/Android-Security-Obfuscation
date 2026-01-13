package b;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.z;
import com.example.sample.MainActivity;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* renamed from: d, reason: collision with root package name */
    public final long f257d = SystemClock.uptimeMillis() + 10000;

    /* renamed from: e, reason: collision with root package name */
    public Runnable f258e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f259f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MainActivity f260g;

    public h(MainActivity mainActivity) {
        this.f260g = mainActivity;
    }

    public final void a(View view) {
        if (this.f259f) {
            return;
        }
        this.f259f = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        p3.g.e(runnable, "runnable");
        this.f258e = runnable;
        View decorView = this.f260g.getWindow().getDecorView();
        p3.g.d(decorView, "getDecorView(...)");
        if (!this.f259f) {
            decorView.postOnAnimation(new z(2, this));
        } else if (p3.g.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z4;
        Runnable runnable = this.f258e;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f257d) {
                this.f259f = false;
                this.f260g.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f258e = null;
        s sVar = (s) this.f260g.f272j.getValue();
        synchronized (sVar.f287a) {
            z4 = sVar.f288b;
        }
        if (z4) {
            this.f259f = false;
            this.f260g.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f260g.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
