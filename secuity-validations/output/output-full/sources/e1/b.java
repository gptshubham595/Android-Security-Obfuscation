package e1;

import android.graphics.Matrix;
import android.os.Build;
import android.view.Choreographer;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.lifecycle.e0;
import b1.i0;
import c1.w;
import java.util.ArrayList;
import java.util.Objects;
import l1.e;
import l1.f0;
import l1.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final View f1113a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f1114b;

    public b(View view) {
        this.f1113a = view;
        this.f1114b = a.a.w(new i0(6, this));
    }

    public AutofillId a(long j4) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionG = e0.g(this.f1114b);
        a aVarQ = a.a.q(this.f1113a);
        Objects.requireNonNull(aVarQ);
        return c2.a.b(contentCaptureSessionG, c1.i0.c(aVarQ.f1112a), j4);
    }

    public b(ContentCaptureSession contentCaptureSession, View view) {
        this.f1114b = contentCaptureSession;
        this.f1113a = view;
    }

    public b(View view, w wVar) {
        new b(view);
        Choreographer.getInstance();
        this.f1113a = view;
        long j4 = f0.f1965b;
        int length = new e("", 0).f1957e.length();
        int i4 = f0.f1966c;
        int i5 = (int) (j4 >> 32);
        int i6 = i5 < 0 ? 0 : i5;
        i6 = i6 > length ? length : i6;
        int i7 = (int) (j4 & 4294967295L);
        int i8 = i7 >= 0 ? i7 : 0;
        length = i8 <= length ? i8 : length;
        if (i6 != i5 || length != i7) {
            y.b(i6, length);
        }
        int i9 = p1.b.f2503e;
        new ArrayList();
        this.f1114b = a.a.w(new i0(7, this));
        new CursorAnchorInfo.Builder();
        new Matrix();
    }
}
