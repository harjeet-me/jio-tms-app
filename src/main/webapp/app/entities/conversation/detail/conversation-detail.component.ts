import { Component, input } from '@angular/core';
import { RouterModule } from '@angular/router';

import SharedModule from 'app/shared/shared.module';
import { IConversation } from '../conversation.model';

@Component({
  selector: 'jhi-conversation-detail',
  templateUrl: './conversation-detail.component.html',
  imports: [SharedModule, RouterModule],
})
export class ConversationDetailComponent {
  conversation = input<IConversation | null>(null);

  previousState(): void {
    window.history.back();
  }
}
