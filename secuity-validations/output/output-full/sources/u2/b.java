package u2;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f3080a;

    /* renamed from: b, reason: collision with root package name */
    public final e f3081b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f3082c;

    /* renamed from: d, reason: collision with root package name */
    public final File f3083d;

    /* renamed from: e, reason: collision with root package name */
    public final String f3084e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3085f = false;

    /* renamed from: g, reason: collision with root package name */
    public c[] f3086g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f3087h;

    public b(AssetManager assetManager, Executor executor, e eVar, String str, File file) {
        byte[] bArr;
        this.f3080a = executor;
        this.f3081b = eVar;
        this.f3084e = str;
        this.f3083d = file;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 < 31) {
            switch (i4) {
                case 24:
                case 25:
                    bArr = f.f3104h;
                    break;
                case 26:
                    bArr = f.f3103g;
                    break;
                case 27:
                    bArr = f.f3102f;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = f.f3101e;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = f.f3100d;
        }
        this.f3082c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e4) {
            String message = e4.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.f3081b.d();
            return null;
        }
    }

    public final void b(final int i4, final Serializable serializable) {
        this.f3080a.execute(new Runnable() { // from class: u2.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f3077d.f3081b.e(i4, serializable);
            }
        });
    }
}
