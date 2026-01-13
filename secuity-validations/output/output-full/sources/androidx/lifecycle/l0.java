package androidx.lifecycle;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.example.sample.MainActivity;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final /* synthetic */ class l0 implements o3.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f203d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainActivity f204e;

    public /* synthetic */ l0(MainActivity mainActivity, int i4) {
        this.f203d = i4;
        this.f204e = mainActivity;
    }

    @Override // o3.a
    public final Object a() {
        switch (this.f203d) {
            case 0:
                return k0.d(this.f204e);
            case 1:
                this.f204e.reportFullyDrawn();
                return d3.n.f1059a;
            case 2:
                MainActivity mainActivity = this.f204e;
                return new b.s(mainActivity.f271i, new l0(mainActivity, 1));
            case 3:
                t2.a aVar = new t2.a();
                b1.m mVar = ((b.v) this.f204e.f283u.getValue()).f292b;
                if (((LinkedHashSet) mVar.f451c).add(aVar)) {
                    ((t2.e) mVar.f450b).a(mVar, aVar, -1);
                }
                return aVar;
            case 4:
                MainActivity mainActivity2 = this.f204e;
                return new o0(mainActivity2.getApplication(), mainActivity2, mainActivity2.getIntent() != null ? mainActivity2.getIntent().getExtras() : null);
            case 5:
                MainActivity mainActivity3 = this.f204e;
                b.v vVar = new b.v(new z(1, mainActivity3));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (p3.g.a(Looper.myLooper(), Looper.getMainLooper())) {
                        mainActivity3.f38d.a(new b.c(vVar, mainActivity3));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new b.b(0, mainActivity3, vVar));
                    }
                }
                return vVar;
            default:
                MainActivity mainActivity4 = this.f204e;
                mainActivity4.f38d.a(new v2.b(mainActivity4, 0));
                return d3.n.f1059a;
        }
    }
}
