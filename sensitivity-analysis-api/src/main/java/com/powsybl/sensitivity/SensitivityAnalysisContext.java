/*
 * Copyright (c) 2026, RTE (http://www.rte-france.com)
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 * SPDX-License-Identifier: MPL-2.0
 */
package com.powsybl.sensitivity;

import com.powsybl.iidm.network.Network;

/**
 * What a {@link SensitivityAnalysisProvider} has prepared to analyse a network, and that it keeps from one analysis to
 * the next one: {@link SensitivityAnalysisProvider#createContext creating} it once and
 * {@link SensitivityAnalysisProvider#run(SensitivityAnalysisContext, SensitivityFactorReader, SensitivityResultWriter,
 * SensitivityAnalysisRunParameters) running} several analyses on it saves the work which only depends on the network
 * and on the parameters.
 *
 * <p>What it holds is up to the provider: the caller only decides how long it lives.
 * <ul>
 *     <li>It is bound to the variant of the network it has been created for, as this variant was at that time: the
 *     network must not be modified as long as analyses are run on the context. What differs from one analysis to
 *     another is given by the run parameters (contingencies, actions, operator strategies).</li>
 *     <li>It is not thread safe: analyses on the same context must be run one after the other. Concurrent analyses of
 *     the same network need a context each.</li>
 *     <li>It must be {@link #close() closed} to release what the provider has kept.</li>
 * </ul>
 *
 * @author Geoffroy Jamgotchian {@literal <geoffroy.jamgotchian at rte-france.com>}
 */
public interface SensitivityAnalysisContext extends AutoCloseable {

    /**
     * The network the context has been created for.
     */
    Network getNetwork();

    /**
     * The variant of the network the context has been created for.
     */
    String getWorkingVariantId();

    /**
     * The parameters the context has been created with.
     */
    SensitivityAnalysisParameters getParameters();

    /**
     * Releases what the provider has kept. No analysis can be run on a closed context. Closing a context which is
     * already closed does nothing.
     */
    @Override
    void close();

    boolean isClosed();
}
