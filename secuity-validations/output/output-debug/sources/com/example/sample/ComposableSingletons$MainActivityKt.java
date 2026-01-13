package com.example.sample;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.example.sample.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MainActivity.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ComposableSingletons$MainActivityKt {
    public static final ComposableSingletons$MainActivityKt INSTANCE = new ComposableSingletons$MainActivityKt();

    /* renamed from: lambda-1, reason: not valid java name */
    public static Function3<PaddingValues, Composer, Integer, Unit> f60lambda1 = ComposableLambdaKt.composableLambdaInstance(453742250, false, new Function3<PaddingValues, Composer, Integer, Unit>() { // from class: com.example.sample.ComposableSingletons$MainActivityKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(PaddingValues paddingValues, Composer composer, Integer num) {
            invoke(paddingValues, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(PaddingValues innerPadding, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
            ComposerKt.sourceInformation($composer, "C22@861L139:MainActivity.kt#7tnxkr");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(innerPadding) ? 4 : 2;
            }
            if (($dirty & 19) != 18 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(453742250, $dirty, -1, "com.example.sample.ComposableSingletons$MainActivityKt.lambda-1.<anonymous> (MainActivity.kt:22)");
                }
                MainActivityKt.Greeting("Android", PaddingKt.padding(Modifier.INSTANCE, innerPadding), $composer, 6, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-2, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f61lambda2 = ComposableLambdaKt.composableLambdaInstance(1693496857, false, new Function2<Composer, Integer, Unit>() { // from class: com.example.sample.ComposableSingletons$MainActivityKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C21@779L239:MainActivity.kt#7tnxkr");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1693496857, $changed, -1, "com.example.sample.ComposableSingletons$MainActivityKt.lambda-2.<anonymous> (MainActivity.kt:21)");
                }
                ScaffoldKt.m2099ScaffoldTvnljyQ(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, null, 0, 0L, 0L, null, ComposableSingletons$MainActivityKt.INSTANCE.m7247getLambda1$app_debugNoObfuscation(), $composer, 805306374, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-3, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f62lambda3 = ComposableLambdaKt.composableLambdaInstance(811840967, false, new Function2<Composer, Integer, Unit>() { // from class: com.example.sample.ComposableSingletons$MainActivityKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C20@749L283:MainActivity.kt#7tnxkr");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(811840967, $changed, -1, "com.example.sample.ComposableSingletons$MainActivityKt.lambda-3.<anonymous> (MainActivity.kt:20)");
                }
                ThemeKt.SampleTheme(false, false, ComposableSingletons$MainActivityKt.INSTANCE.m7248getLambda2$app_debugNoObfuscation(), $composer, 384, 3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* renamed from: lambda-4, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f63lambda4 = ComposableLambdaKt.composableLambdaInstance(494849050, false, new Function2<Composer, Integer, Unit>() { // from class: com.example.sample.ComposableSingletons$MainActivityKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C44@1296L19:MainActivity.kt#7tnxkr");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(494849050, $changed, -1, "com.example.sample.ComposableSingletons$MainActivityKt.lambda-4.<anonymous> (MainActivity.kt:44)");
            }
            MainActivityKt.Greeting("Android", null, $composer, 6, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* renamed from: getLambda-1$app_debugNoObfuscation, reason: not valid java name */
    public final Function3<PaddingValues, Composer, Integer, Unit> m7247getLambda1$app_debugNoObfuscation() {
        return f60lambda1;
    }

    /* renamed from: getLambda-2$app_debugNoObfuscation, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7248getLambda2$app_debugNoObfuscation() {
        return f61lambda2;
    }

    /* renamed from: getLambda-3$app_debugNoObfuscation, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7249getLambda3$app_debugNoObfuscation() {
        return f62lambda3;
    }

    /* renamed from: getLambda-4$app_debugNoObfuscation, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m7250getLambda4$app_debugNoObfuscation() {
        return f63lambda4;
    }
}
